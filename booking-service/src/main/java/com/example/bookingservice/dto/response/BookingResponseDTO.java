package com.example.bookingservice.dto.response;

import com.example.bookingservice.dto.request.GuestDTO;
import com.example.bookingservice.model.AccommodationType;
import com.example.bookingservice.model.BookingStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@Schema(description = "Podaci o rezervaciji")
public class BookingResponseDTO {
    @Schema(description = "Jedinstveni identifikator rezervacije")
    private Long id;

    @Schema(description = "ID smestajne jedinice")
    private Long unitId;

    @Schema(description = "Tip smestaja")
    private AccommodationType unitType;

    @Schema(description = "Podaci o gostu")
    private GuestDTO guest;

    @Schema(description = "Politika otkazivanja")
    private CancellationPolicyDTO cancellationPolicy;

    @Schema(description = "Datum prijave")
    private LocalDate startDate;

    @Schema(description = "Datum odjave")
    private LocalDate endDate;

    @Schema(description = "Ukupna cena rezervacije")
    private BigDecimal totalPrice;

    @Schema(description = "Trenutni status rezervacije")
    private BookingStatus status;

    @Schema(description = "Lista dodatnih usluga")
    private List<AddOnItemDTO> addOnItems;
}
