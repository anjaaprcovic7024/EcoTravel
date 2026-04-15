package com.example.authservice.controller;

import com.example.authservice.dto.AuthResponseDTO;
import com.example.authservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @GetMapping("/validate")
    public ResponseEntity<AuthResponseDTO> validateApiKey(
            @RequestHeader(value = "X-API-KEY", required = false) String apiKey) {

        if (apiKey == null || apiKey.isBlank()) {
            return ResponseEntity.ok(new AuthResponseDTO(null, null, null, false));
        }

        return ResponseEntity.ok(authService.validateApiKey(apiKey));
    }
}
