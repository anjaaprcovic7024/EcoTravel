package org.example.guides.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LanguageRequestDTO {

    @NotBlank
    private String languageName;

    @NotBlank
    private String languageCode;
}