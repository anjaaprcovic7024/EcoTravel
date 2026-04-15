package org.example.adventures.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Schema(description = "Podaci za kreiranje recenzije avanture")
public class AdventureReviewRequestDTO {

    @NotNull(message = "Ocena je obavezna")
    @Min(value = 1, message = "Ocena mora biti najmanje 1")
    @Max(value = 5, message = "Ocena mora biti najvise 5")
    @Schema(description = "Ocena od 1 do 5", example = "5", minimum = "1", maximum = "5")
    private Integer rating;

    @Size(max = 1000, message = "Komentar ne sme biti duzi od 1000 karaktera")
    @Schema(description = "Tekstualni komentar", example = "Odlicno iskustvo!")
    private String comment;

    @NotNull(message = "ID avanture je obavezan")
    @Schema(description = "ID avanture za koju se ostavlja recenzija", example = "1")
    private Long adventureId;
}