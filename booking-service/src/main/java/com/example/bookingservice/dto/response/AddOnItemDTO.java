package com.example.bookingservice.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "Dodatna usluga uz rezervaciju")
public class AddOnItemDTO {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Jedinstveni identifikator dodatne usluge")
    private Long id;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "ID rezervacije kojoj pripada usluga")
    private Long bookingId;

    @Schema(description = "Naziv dodatne usluge", example = "Dorucak")
    private String serviceName;

    @Schema(description = "Cena dodatne usluge", example = "15.00")
    private BigDecimal price;
}
