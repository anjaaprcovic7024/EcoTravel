package com.example.authservice.service;

import com.example.authservice.dto.AuthResponseDTO;
import com.example.authservice.model.User;
import com.example.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public AuthResponseDTO validateApiKey(String apiKey) {
        Optional<User> userOpt = userRepository.findByApiKey(apiKey);

        if (userOpt.isEmpty()) {
            return new AuthResponseDTO(null, null, null, false);
        }

        User user = userOpt.get();
        return new AuthResponseDTO(
            user.getId(),
            user.getUsername(),
            user.getRole().getName(),
            true
        );
    }
}
