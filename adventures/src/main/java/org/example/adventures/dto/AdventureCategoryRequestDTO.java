package org.example.adventures.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Podaci za kreiranje kategorije avanture")
public class AdventureCategoryRequestDTO {

    @NotBlank(message = "Naziv kategorije ne sme biti prazan")
    @Size(max = 100, message = "Naziv ne sme biti duzi od 100 karaktera")
    @Schema(description = "Naziv kategorije", example = "Vodeni sportovi")
    private String name;

    @Schema(description = "Opis kategorije", example = "Avanture na vodi - rafting, kajak, ronjenje")
    private String description;
}