package com.example.financeservice.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "Objekat za prenos podataka o poreskoj stopi")
public class TaxRateDTO {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Jedinstveni identifikator poreske stope")
    private Long id;

    @Schema(description = "Naziv poreza", example = "PDV")
    private String taxName;

    @Schema(description = "Procenat poreza", example = "20.00")
    private BigDecimal percentage;
}
