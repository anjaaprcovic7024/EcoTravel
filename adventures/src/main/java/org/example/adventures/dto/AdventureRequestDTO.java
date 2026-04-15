package org.example.adventures.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Schema(description = "Podaci za kreiranje ili izmenu avanture")
public class AdventureRequestDTO {

    @NotBlank(message = "Naziv avanture ne sme biti prazan")
    @Schema(description = "Naziv avanture", example = "Rafting na Tari")
    private String title;

    @Schema(description = "Opis avanture", example = "Uzbudljiv rafting kroz Kanjon Tare")
    private String description;

    @NotBlank(message = "Nivo tezine ne sme biti prazan")
    @Pattern(regexp = "LAKA|SREDNJA|TESKA", message = "Tezina mora biti: LAKA, SREDNJA ili TESKA")
    @Schema(description = "Nivo tezine avanture", example = "SREDNJA", allowableValues = {"LAKA", "SREDNJA", "TESKA"})
    private String difficultyLevel;

    @NotNull(message = "Osnovna cena je obavezna")
    @Positive(message = "Osnovna cena mora biti pozitivan broj")
    @Schema(description = "Osnovna cena u dinarima", example = "4500.00")
    private Double basePrice;

    @NotNull(message = "ID kategorije je obavezan")
    @Schema(description = "ID kategorije kojoj avantura pripada", example = "1")
    private Long categoryId;
}