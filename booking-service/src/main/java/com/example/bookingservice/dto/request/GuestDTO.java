package com.example.bookingservice.dto.request;

import com.example.bookingservice.model.GuestType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Podaci o gostu")
public class GuestDTO {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Jedinstveni identifikator gosta")
    private Long id;

    @NotBlank(message = "Ime je obavezno")
    @Schema(description = "Ime gosta", example = "Marko")
    private String firstName;

    @NotBlank(message = "Prezime je obavezno")
    @Schema(description = "Prezime gosta", example = "Markovic")
    private String lastName;

    @NotBlank(message = "Email je obavezan")
    @Email(message = "Email mora biti validan")
    @Schema(description = "Email adresa gosta", example = "marko.markovic@example.com")
    private String email;

    @Schema(description = "Broj telefona gosta", example = "+381641234567")
    private String phoneNumber;

    @NotNull(message = "Tip gosta je obavezan")
    @Schema(description = "Tip gosta (REGULAR ili CORPORATE)", example = "REGULAR")
    private GuestType guestType = GuestType.REGULAR;

    @Schema(description = "Naziv firme (samo za CORPORATE goste)", example = "Tech Solutions d.o.o.")
    private String companyName;

    @Schema(description = "PIB firme (samo za CORPORATE goste)", example = "123456789")
    private String taxId;
}
