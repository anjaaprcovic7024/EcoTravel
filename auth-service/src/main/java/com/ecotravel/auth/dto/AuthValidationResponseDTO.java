package com.ecotravel.auth.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthValidationResponseDTO {

    private boolean valid;
    private String username;
    private Set<String> roles;
    private String message;
}