package com.example.bookingservice.dto.response;

import com.example.bookingservice.model.BookingStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "Zapis o promeni statusa rezervacije")
public class BookingStatusLogDTO {
    @Schema(description = "Jedinstveni identifikator zapisa")
    private Long id;

    @Schema(description = "ID rezervacije")
    private Long bookingId;

    @Schema(description = "Prethodni status")
    private BookingStatus oldStatus;

    @Schema(description = "Novi status")
    private BookingStatus newStatus;

    @Schema(description = "Vreme promene statusa")
    private LocalDateTime changedAt;
}
