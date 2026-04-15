package org.example.adventures.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class AdventureCategoryResponseDTO {

    private Long id;
    @Schema(description = "Naziv kategorije", example = "Vodeni sportovi")
    private String name;
    @Schema(description = "Opis kategorije", example = "Avanture na vodi - rafting, kajak, ronjenje")
    private String description;
}