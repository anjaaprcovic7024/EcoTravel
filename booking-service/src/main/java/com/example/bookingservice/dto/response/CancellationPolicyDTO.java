package com.example.bookingservice.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "Politika otkazivanja rezervacije")
public class CancellationPolicyDTO {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Jedinstveni identifikator politike")
    private Long id;

    @Schema(description = "Naziv politike otkazivanja", example = "Besplatno otkazivanje 48h ranije")
    private String policyName;

    @Schema(description = "Procenat povrata (0-100)", example = "100.00")
    private BigDecimal refundPercentage;
}
