package org.example.adventures.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "Podaci za kreiranje termina")
public class TimeSlotRequestDTO {

    @NotNull(message = "Vreme pocetka je obavezno")
    @Future(message = "Vreme pocetka mora biti u buducnosti")
    @Schema(description = "Vreme pocetka termina", example = "2026-06-01T09:00:00")
    private LocalDateTime startTime;

    @NotNull(message = "Vreme zavrsetka je obavezno")
    @Future(message = "Vreme zavrsetka mora biti u buducnosti")
    @Schema(description = "Vreme zavrsetka termina", example = "2026-06-01T17:00:00")
    private LocalDateTime endTime;

    @NotNull(message = "Maksimalan broj ucesnika je obavezan")
    @Positive(message = "Maksimalan broj ucesnika mora biti pozitivan")
    @Schema(description = "Maksimalan broj ucesnika", example = "12")
    private Integer maxParticipants;

    @NotNull(message = "Trenutna popunjenost je obavezna")
    @Min(value = 0, message = "Trenutna popunjenost ne moze biti negativna")
    @Schema(description = "Trenutna popunjenost", example = "0")
    private Integer currentOccupancy;

    @NotNull(message = "ID avanture je obavezan")
    @Schema(description = "ID avanture kojoj termin pripada", example = "1")
    private Long adventureId;
}