package org.example.guides.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Schema(description = "Podaci za kreiranje ili izmenu profila vodica")
public class GuideProfileRequestDTO {

    @NotBlank(message = "Ime ne sme biti prazno")
    @Size(max = 100, message = "Ime ne sme biti duze od 100 karaktera")
    @Schema(description = "Ime vodica", example = "Marko")
    private String firstName;

    @NotBlank(message = "Prezime ne sme biti prazno")
    @Size(max = 100, message = "Prezime ne sme biti duze od 100 karaktera")
    @Schema(description = "Prezime vodica", example = "Petrovic")
    private String lastName;

    @Size(max = 2000, message = "Bio ne sme biti duzi od 2000 karaktera")
    @Schema(description = "Kratka biografija vodica")
    private String bio;

    // @Min/@Max ne rade na Double — koristimo @DecimalMin/@DecimalMax
    @DecimalMin(value = "0.0", message = "Ocena ne sme biti manja od 0")
    @DecimalMax(value = "5.0", message = "Ocena ne sme biti veca od 5")
    @Schema(description = "Ocena vodica (0.0 - 5.0)", example = "4.9", minimum = "0", maximum = "5")
    private Double rating;

    @Email(message = "Email adresa nije validna")
    @Schema(description = "Email adresa", example = "marko.petrovic@example.com")
    private String email;

    @Pattern(regexp = "^[+]?[0-9\\s\\-()]{6,20}$", message = "Broj telefona nije validan")
    @Schema(description = "Broj telefona", example = "+381601234567")
    private String phone;
}