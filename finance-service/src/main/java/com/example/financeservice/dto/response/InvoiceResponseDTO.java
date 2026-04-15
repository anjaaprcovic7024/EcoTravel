package com.example.financeservice.dto.response;

import com.example.financeservice.model.InvoiceStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@Schema(description = "Odgovor sa podacima o fakturi")
public class InvoiceResponseDTO {
    @Schema(description = "Jedinstveni identifikator fakture")
    private Long id;

    @Schema(description = "ID povezane rezervacije")
    private Long bookingId;

    @Schema(description = "Informacije o poreskoj stopi")
    private TaxRateDTO taxRate;

    @Schema(description = "Iznos pre poreza")
    private BigDecimal subtotal;

    @Schema(description = "Ukupni iznos sa porezom")
    private BigDecimal totalAmount;

    @Schema(description = "Trenutni status fakture")
    private InvoiceStatus status;

    @Schema(description = "Rok placanja fakture")
    private LocalDate dueDate;

    @Schema(description = "Datum kreiranja fakture")
    private LocalDate createdAt;

    @Schema(description = "Naziv firme (samo za CORPORATE fakture)")
    private String companyName;

    @Schema(description = "PIB firme (samo za CORPORATE fakture)")
    private String taxId;

    @Schema(description = "Lista transakcija za ovu fakturu")
    private List<TransactionResponseDTO> transactions;
}
