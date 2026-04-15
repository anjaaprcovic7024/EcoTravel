package com.example.bookingservice.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "Odgovor nakon otkazivanja rezervacije")
public class CancelBookingResponseDTO {
    @Schema(description = "ID otkazane rezervacije")
    private Long bookingId;

    @Schema(description = "Originalna ukupna cena")
    private BigDecimal originalPrice;

    @Schema(description = "Primenjeni procenat povrata")
    private BigDecimal refundPercentage;

    @Schema(description = "Izracunati iznos povrata")
    private BigDecimal refundAmount;

    @Schema(description = "Poruka o otkazivanju")
    private String message;
}
