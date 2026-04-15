package com.example.financeservice.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Schema(description = "Zahtev za kreiranje fakture")
public class InvoiceRequestDTO {
    @NotNull(message = "ID rezervacije je obavezan")
    @Schema(description = "ID povezane rezervacije", example = "1")
    private Long bookingId;

    @NotNull(message = "Medjuzbir je obavezan")
    @Positive(message = "Medjuzbir mora biti pozitivan")
    @Schema(description = "Iznos pre poreza", example = "500.00")
    private BigDecimal subtotal;

    @NotNull(message = "Rok placanja je obavezan")
    @Schema(description = "Rok placanja fakture", example = "2025-06-15")
    private LocalDate dueDate;
}
