package com.example.financeservice.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "Zahtev za kreiranje transakcije")
public class TransactionRequestDTO {
    @NotNull(message = "ID fakture je obavezan")
    @Schema(description = "ID fakture koja se placa", example = "1")
    private Long invoiceId;

    @NotNull(message = "ID nacina placanja je obavezan")
    @Schema(description = "ID koriscenog nacina placanja", example = "1")
    private Long paymentMethodId;

    @NotNull(message = "Iznos je obavezan")
    @Positive(message = "Iznos mora biti pozitivan")
    @Schema(description = "Iznos transakcije", example = "600.00")
    private BigDecimal amount;
}
