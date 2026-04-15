package com.example.financeservice.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "Zahtev za kreiranje poreske stope")
public class TaxRateRequestDTO {
    @NotBlank(message = "Naziv poreza je obavezan")
    @Schema(description = "Naziv poreza", example = "PDV")
    private String taxName;

    @NotNull(message = "Procenat poreza je obavezan")
    @DecimalMin(value = "0.00", message = "Procenat poreza ne moze biti negativan")
    @Schema(description = "Procenat poreza", example = "20.00")
    private BigDecimal percentage;
}
