package org.example.guides.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CertificationResponseDTO {

    private Long id;
    @Schema(description = "Naziv sertifikata", example = "Sertifikat gorskog vodica")
    private String name;
    @Schema(description = "Naziv tela koje je izdalo sertifikat", example = "Planinski savez Srbije")
    private String issuingBody;
    @Schema(description = "Datum isteka sertifikata", example = "2027-12-31")
    private LocalDate expiryDate;
}