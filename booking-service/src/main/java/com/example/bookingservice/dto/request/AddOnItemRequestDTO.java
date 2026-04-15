package com.example.bookingservice.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "Zahtev za kreiranje dodatne usluge")
public class AddOnItemRequestDTO {

    @NotNull(message = "ID rezervacije je obavezan")
    @Schema(description = "ID rezervacije kojoj se dodaje usluga", example = "1")
    private Long bookingId;

    @NotBlank(message = "Naziv usluge je obavezan")
    @Schema(description = "Naziv dodatne usluge", example = "Dorucak")
    private String serviceName;

    @NotNull(message = "Cena je obavezna")
    @Positive(message = "Cena mora biti pozitivna")
    @Schema(description = "Cena dodatne usluge", example = "15.00")
    private BigDecimal price;
}
