package com.example.gatewayservice.filter;

import com.example.gatewayservice.dto.AuthResponseDTO;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@Component
public class AuthFilter implements GlobalFilter, Ordered {

    private final WebClient authWebClient;

    private static final List<String> PUBLIC_PATHS = List.of(
        "/api/auth", "/actuator", "/h2-console"
    );

    public AuthFilter(WebClient authWebClient) {
        this.authWebClient = authWebClient;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();
        HttpMethod method = exchange.getRequest().getMethod();
        long startTime = System.currentTimeMillis();

        String traceId = UUID.randomUUID().toString();

        if (isPublicPath(path)) {
            return continueWithHeaders(exchange, chain, traceId, null, null, startTime);
        }

        String apiKey = exchange.getRequest().getHeaders().getFirst("X-API-KEY");
        if (apiKey == null || apiKey.isBlank()) {
            return unauthorized(exchange, "Missing API key");
        }

        return authWebClient.get()
            .uri("/api/auth/validate")
            .header("X-API-KEY", apiKey)
            .retrieve()
            .bodyToMono(AuthResponseDTO.class)
            .flatMap(authResponse -> {
                if (!authResponse.isValid()) {
                    return unauthorized(exchange, "Invalid API key");
                }

                if (requiresAdmin(method) && !"ADMIN".equals(authResponse.getRole())) {
                    return forbidden(exchange, "Admin access required");
                }

                return continueWithHeaders(exchange, chain, traceId,
                    authResponse.getUsername(), authResponse.getRole(), startTime);
            })
            .onErrorResume(e -> unauthorized(exchange, "Auth service unavailable"));
    }

    private boolean isPublicPath(String path) {
        return PUBLIC_PATHS.stream().anyMatch(path::startsWith);
    }

    private boolean requiresAdmin(HttpMethod method) {
        return method == HttpMethod.POST || method == HttpMethod.PUT || method == HttpMethod.DELETE;
    }

    private Mono<Void> continueWithHeaders(ServerWebExchange exchange, GatewayFilterChain chain,
                                           String traceId, String username, String role, long startTime) {
        ServerWebExchange mutatedExchange = exchange.mutate()
            .request(builder -> {
                builder.header("X-Trace-Id", traceId);
                if (username != null) {
                    builder.header("X-Authenticated-User", username);
                }
                if (role != null) {
                    builder.header("X-User-Role", role);
                }
            })
            .build();

        return chain.filter(mutatedExchange).then(Mono.fromRunnable(() -> {
            long duration = System.currentTimeMillis() - startTime;
            exchange.getResponse().getHeaders().add("X-Trace-Id", traceId);
            exchange.getResponse().getHeaders().add("X-Response-Time", duration + "ms");
        }));
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange, String message) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        exchange.getResponse().getHeaders().add("X-Error-Message", message);
        return exchange.getResponse().setComplete();
    }

    private Mono<Void> forbidden(ServerWebExchange exchange, String message) {
        exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
        exchange.getResponse().getHeaders().add("X-Error-Message", message);
        return exchange.getResponse().setComplete();
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
