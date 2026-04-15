package com.example.financeservice.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Objekat za prenos podataka o nacinu placanja")
public class PaymentMethodDTO {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Jedinstveni identifikator nacina placanja")
    private Long id;

    @NotBlank(message = "Naziv nacina placanja je obavezan")
    @Schema(description = "Naziv nacina placanja", example = "Kreditna kartica")
    private String methodName;

    @NotNull(message = "Status aktivnosti je obavezan")
    @Schema(description = "Da li je nacin placanja trenutno aktivan", example = "true")
    private Boolean isActive;
}
