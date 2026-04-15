package com.ecotravel.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Component
@Slf4j
public class GlobalAuthFilter implements GlobalFilter, Ordered {

    private final WebClient webClient;

    // Rute koje ne zahtijevaju autentikaciju
    private static final List<String> PUBLIC_PATHS = List.of(
            "/auth/", "/swagger-ui", "/v3/api-docs",
            "/accommodation-docs", "/maintenance-docs", "/actuator"
    );

    // DELETE i POST na kriticne rute zahtijevaju ADMIN ulogu
    private static final List<String> ADMIN_ONLY_PATHS = List.of(
            "/accommodation/api/units",
            "/accommodation/api/facilities",
            "/maintenance/api/workers"
    );

    public GlobalAuthFilter(@Value("${auth.service.url}") String authServiceUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(authServiceUrl)
                .build();
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();
        String traceId = UUID.randomUUID().toString().substring(0, 8);
        long startTime = System.currentTimeMillis();

        // Dodaj Trace ID na svaki zahtjev
        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                .header("X-Trace-Id", traceId)
                .build();

        log.info("[{}] {} {}", traceId, exchange.getRequest().getMethod(), path);

        // Javne rute — preskoci provjeru
        if (isPublicPath(path)) {
            return chain.filter(exchange.mutate().request(mutatedRequest).build())
                    .then(addResponseHeaders(exchange, traceId, startTime, null, null));
        }

        String apiKey = exchange.getRequest().getHeaders().getFirst("X-API-KEY");

        if (apiKey == null || apiKey.isBlank()) {
            log.warn("[{}] Zahtjev bez X-API-KEY headera odbijen", traceId);
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        // Pozovi Auth servis asinhrono (WebClient)
        return webClient.get()
                .uri("/api/auth/validate")
                .header("X-API-KEY", apiKey)
                .retrieve()
                .bodyToMono(AuthValidationResponse.class)
                .flatMap(authResponse -> {
                    if (!authResponse.isValid()) {
                        log.warn("[{}] Nevalidan API kljuc, odbijen pristup", traceId);
                        exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                        return exchange.getResponse().setComplete();
                    }

                    // Provjera uloge za admin rute
                    if (isAdminOnlyPath(path, exchange.getRequest().getMethod())
                            && !hasRole(authResponse.getRoles(), "ADMIN")) {
                        log.warn("[{}] Korisnik {} nema ADMIN ulogu za {}", traceId, authResponse.getUsername(), path);
                        exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                        return exchange.getResponse().setComplete();
                    }

                    String userRole = authResponse.getRoles().isEmpty()
                            ? "UNKNOWN"
                            : authResponse.getRoles().iterator().next();

                    // Proslijedi korisnicke podatke unutrasnjim servisima
                    ServerHttpRequest enrichedRequest = exchange.getRequest().mutate()
                            .header("X-Trace-Id", traceId)
                            .header("X-Authenticated-User", authResponse.getUsername())
                            .header("X-User-Role", userRole)
                            .header("X-API-KEY", apiKey)
                            .build();

                    log.info("[{}] Korisnik {} ({}) pristupa {}", traceId, authResponse.getUsername(), userRole, path);

                    return chain.filter(exchange.mutate().request(enrichedRequest).build())
                            .then(addResponseHeaders(exchange, traceId, startTime, authResponse.getUsername(), userRole));
                })
                .onErrorResume(ex -> {
                    log.error("[{}] Auth servis nedostupan: {}", traceId, ex.getMessage());
                    // Fail open — propusti zahtjev ako auth servis ne radi (opcija je i fail closed)
                    return chain.filter(exchange.mutate().request(mutatedRequest).build())
                            .then(addResponseHeaders(exchange, traceId, startTime, null, null));
                });
    }

    private Mono<Void> addResponseHeaders(ServerWebExchange exchange, String traceId,
                                          long startTime, String username, String role) {
        return Mono.fromRunnable(() -> {
            long processingTime = System.currentTimeMillis() - startTime;
            exchange.getResponse().getHeaders().add("X-Trace-Id", traceId);
            exchange.getResponse().getHeaders().add("X-Processing-Time", processingTime + "ms");
            exchange.getResponse().getHeaders().add("X-Eco-Service", "EcoTravel-Gateway");
            if (username != null) {
                exchange.getResponse().getHeaders().add("X-Authenticated-User", username);
            }
            if (role != null) {
                exchange.getResponse().getHeaders().add("X-User-Role", role);
            }
        });
    }

    private boolean isPublicPath(String path) {
        return PUBLIC_PATHS.stream().anyMatch(path::startsWith);
    }

    private boolean isAdminOnlyPath(String path, HttpMethod method) {
        if (method == HttpMethod.GET) return false;
        return ADMIN_ONLY_PATHS.stream().anyMatch(path::startsWith);
    }

    private boolean hasRole(Set<String> roles, String role) {
        return roles != null && roles.contains(role);
    }

    @Override
    public int getOrder() {
        return -1; // Izvrsava se prvi
    }
}