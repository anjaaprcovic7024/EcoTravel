package com.example.financeservice.dto.response;

import com.example.financeservice.dto.request.PaymentMethodDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Schema(description = "Odgovor sa podacima o transakciji")
public class TransactionResponseDTO {
    @Schema(description = "Jedinstveni identifikator transakcije")
    private Long id;

    @Schema(description = "ID povezane fakture")
    private Long invoiceId;

    @Schema(description = "Informacije o nacinu placanja")
    private PaymentMethodDTO paymentMethod;

    @Schema(description = "Iznos transakcije")
    private BigDecimal amount;

    @Schema(description = "Datum i vreme transakcije")
    private LocalDateTime transactionDate;
}
