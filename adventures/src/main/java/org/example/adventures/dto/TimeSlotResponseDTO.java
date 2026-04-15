package org.example.adventures.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TimeSlotResponseDTO {

    private Long id;
    @Schema(description = "Vreme pocetka termina", example = "2026-06-01T09:00:00")
    private LocalDateTime startTime;
    @Schema(description = "Vreme zavrsetka termina", example = "2026-06-01T17:00:00")
    private LocalDateTime endTime;
    @Schema(description = "Maksimalan broj ucesnika", example = "12")
    private Integer maxParticipants;
    @Schema(description = "ID avanture kojoj termin pripada", example = "1")
    private Integer currentOccupancy;
}