package org.example.adventures.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class GearRequirementResponseDTO {

    private Long id;
    @Schema(description = "Naziv opreme", example = "Prsluk za spasavanje")
    private String itemName;
    @Schema(description = "Da li je oprema obavezna", example = "true")
    private Boolean isMandatory;
}