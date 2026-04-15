package com.ecotravel.gateway.filter;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
public class AuthValidationResponse {
    private boolean valid;
    private String username;
    private Set<String> roles;
    private String message;
}