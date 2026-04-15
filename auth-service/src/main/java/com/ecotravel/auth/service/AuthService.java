package com.ecotravel.auth.service;

import com.ecotravel.auth.dto.AuthValidationResponseDTO;
import com.ecotravel.auth.model.User;
import com.ecotravel.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;

    public AuthValidationResponseDTO validateApiKey(String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            log.warn("Pokusaj pristupa bez API kljuca");
            return new AuthValidationResponseDTO(false, null, Set.of(), "API kljuc je obavezan");
        }

        return userRepository.findByApiKey(apiKey)
                .map(user -> {
                    Set<String> roles = user.getRoles().stream()
                            .map(role -> role.getName())
                            .collect(Collectors.toSet());
                    log.info("Uspjesna validacija za korisnika: {}, uloge: {}", user.getUsername(), roles);
                    return new AuthValidationResponseDTO(true, user.getUsername(), roles, "OK");
                })
                .orElseGet(() -> {
                    log.warn("Nevalidan API kljuc: {}", apiKey);
                    return new AuthValidationResponseDTO(false, null, Set.of(), "Nevalidan API kljuc");
                });
    }

    public AuthValidationResponseDTO validateByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(user -> {
                    Set<String> roles = user.getRoles().stream()
                            .map(role -> role.getName())
                            .collect(Collectors.toSet());
                    return new AuthValidationResponseDTO(true, user.getUsername(), roles, "OK");
                })
                .orElseGet(() ->
                        new AuthValidationResponseDTO(false, null, Set.of(), "Korisnik nije pronadjen")
                );
    }
}