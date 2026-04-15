package org.example.guides.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "Podaci za kreiranje sertifikata vodica")
public class CertificationRequestDTO {

    @NotBlank(message = "Naziv sertifikata ne sme biti prazan")
    @Size(max = 200, message = "Naziv ne sme biti duzi od 200 karaktera")
    @Schema(description = "Naziv sertifikata", example = "Sertifikat gorskog vodica")
    private String name;

    @Size(max = 200, message = "Naziv izdavaca ne sme biti duzi od 200 karaktera")
    @Schema(description = "Naziv tela koje je izdalo sertifikat", example = "Planinski savez Srbije")
    private String issuingBody;

    @NotNull(message = "Datum isteka je obavezan")
    @Future(message = "Datum isteka mora biti u buducnosti")
    @Schema(description = "Datum isteka sertifikata", example = "2027-12-31")
    private LocalDate expiryDate;

    @NotNull(message = "ID vodica je obavezan")
    @Schema(description = "ID vodica kome pripada sertifikat", example = "1")
    private Long guideId;
}