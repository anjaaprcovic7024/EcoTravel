package org.example.guides.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Prikaz podataka o vodicu")
@JsonPropertyOrder({"id", "firstName", "lastName", "bio", "rating", "email", "phone"})
public class GuideProfileResponseDTO {

    @Schema(description = "Jedinstveni identifikator vodica", example = "1")
    private Long id;

    @Schema(description = "Ime", example = "Marko")
    private String firstName;

    @Schema(description = "Prezime", example = "Petrovic")
    private String lastName;

    @Schema(description = "Biografija")
    private String bio;

    @Schema(description = "Ocena (0.0 - 5.0)", example = "4.9")
    private Double rating;

    @Schema(description = "Email adresa", example = "marko@example.com")
    private String email;

    @Schema(description = "Broj telefona", example = "+381601234567")
    private String phone;
}