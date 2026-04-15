package com.example.bookingservice.dto.request;

import com.example.bookingservice.model.AccommodationType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Schema(description = "Podaci za kreiranje rezervacije")
public class BookingRequestDTO {
    @NotNull(message = "ID smestajne jedinice je obavezan")
    @Schema(description = "ID smestajne jedinice", example = "1")
    private Long unitId;

    @NotNull(message = "Tip smestaja je obavezan")
    @Schema(description = "Tip smestaja (STANDARD, ECO_FRIENDLY, TOURISM)", example = "STANDARD")
    private AccommodationType unitType;

    @NotNull(message = "ID gosta je obavezan")
    @Schema(description = "ID gosta koji pravi rezervaciju", example = "1")
    private Long guestId;

    @NotNull(message = "ID politike otkazivanja je obavezan")
    @Schema(description = "ID politike otkazivanja", example = "1")
    private Long policyId;

    @NotNull(message = "Datum pocetka je obavezan")
    @Schema(description = "Datum prijave", example = "2025-06-01")
    private LocalDate startDate;

    @NotNull(message = "Datum zavrsetka je obavezan")
    @Future(message = "Datum zavrsetka mora biti u buducnosti")
    @Schema(description = "Datum odjave", example = "2025-06-07")
    private LocalDate endDate;

    @NotNull(message = "Ukupna cena je obavezna")
    @Positive(message = "Ukupna cena mora biti pozitivna")
    @Schema(description = "Ukupna cena rezervacije", example = "500.00")
    private BigDecimal totalPrice;
}
