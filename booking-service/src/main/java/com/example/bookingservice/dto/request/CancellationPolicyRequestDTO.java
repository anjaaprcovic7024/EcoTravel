package com.example.bookingservice.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "Zahtev za kreiranje politike otkazivanja")
public class CancellationPolicyRequestDTO {
    @NotBlank(message = "Naziv politike je obavezan")
    @Schema(description = "Naziv politike otkazivanja", example = "Fleksibilno otkazivanje")
    private String policyName;

    @NotNull(message = "Procenat povrata je obavezan")
    @DecimalMin(value = "0.00", message = "Procenat povrata ne moze biti manji od 0")
    @DecimalMax(value = "100.00", message = "Procenat povrata ne moze biti veci od 100")
    @Schema(description = "Procenat povrata (0-100)", example = "75.00")
    private BigDecimal refundPercentage;
}
