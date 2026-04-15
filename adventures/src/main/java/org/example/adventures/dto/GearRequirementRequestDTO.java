package org.example.adventures.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Podaci za kreiranje zahteva za opremu")
public class GearRequirementRequestDTO {

    @NotBlank(message = "Naziv opreme ne sme biti prazan")
    @Size(max = 150, message = "Naziv ne sme biti duzi od 150 karaktera")
    @Schema(description = "Naziv opreme", example = "Prsluk za spasavanje")
    private String itemName;

    @NotNull(message = "Polje isMandatory je obavezno")
    @Schema(description = "Da li je oprema obavezna", example = "true")
    private Boolean isMandatory;

    @NotNull(message = "ID avanture je obavezan")
    @Schema(description = "ID avanture kojoj oprema pripada", example = "1")
    private Long adventureId;
}