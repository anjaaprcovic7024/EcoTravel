package org.example.adventures.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Prikaz podataka o avanturi")
public class AdventureResponseDTO {

    @Schema(description = "Jedinstveni identifikator avanture", example = "1")
    private Long id;

    @Schema(description = "Naziv avanture", example = "Rafting na Tari")
    private String title;

    @Schema(description = "Opis avanture")
    private String description;

    @Schema(description = "Nivo tezine", example = "SREDNJA")
    private String difficultyLevel;

    @Schema(description = "Osnovna cena u dinarima", example = "4500.00")
    private Double basePrice;

    @Schema(description = "Naziv kategorije", example = "Vodeni sportovi")
    private String categoryName;
}