package com.ecotravel.auth.controller;

import com.ecotravel.auth.dto.AuthValidationResponseDTO;
import com.ecotravel.auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Auth Service", description = "Validacija korisnika i API kljuceva")
public class AuthController {

    private final AuthService authService;

    @GetMapping("/validate")
    @Operation(summary = "Validacija API kljuca",
            description = "Gateway poziva ovaj endpoint za svaki dolazni zahtev")
    public ResponseEntity<AuthValidationResponseDTO> validate(
            @RequestHeader(value = "X-API-KEY", required = false) String apiKey) {
        AuthValidationResponseDTO result = authService.validateApiKey(apiKey);
        if (!result.isValid()) {
            return ResponseEntity.status(401).body(result);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/validate/username/{username}")
    @Operation(summary = "Validacija po korisnickom imenu")
    public ResponseEntity<AuthValidationResponseDTO> validateByUsername(
            @PathVariable String username) {
        AuthValidationResponseDTO result = authService.validateByUsername(username);
        if (!result.isValid()) {
            return ResponseEntity.status(404).body(result);
        }
        return ResponseEntity.ok(result);
    }
}