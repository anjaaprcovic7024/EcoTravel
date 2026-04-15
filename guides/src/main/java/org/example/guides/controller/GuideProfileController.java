package org.example.guides.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.guides.dto.*;
import org.example.guides.service.GuideProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guides")
@RequiredArgsConstructor
@Tag(name = "Vodici", description = "Upravljanje profilima vodica")
public class GuideProfileController {

    private final GuideProfileService guideProfileService;

    @Operation(summary = "Filtriranje vodica po minimalnoj oceni")
    @ApiResponse(responseCode = "200", description = "Lista filtriranih vodica")
    @GetMapping("/filter")
    public ResponseEntity<List<GuideProfileResponseDTO>> filter(
            @Parameter(description = "Minimalna ocena vodica") @RequestParam(required = false) Double minRating
    ) {
        return ResponseEntity.ok(guideProfileService.filter(minRating));
    }

    @Operation(summary = "Broj sertifikata vodica")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Broj sertifikata"),
            @ApiResponse(responseCode = "404", description = "Vodic nije pronadjen")
    })
    @GetMapping("/{id}/certification-count")
    public ResponseEntity<Integer> certificationCount(
            @Parameter(description = "ID vodica") @PathVariable Long id
    ) {
        return ResponseEntity.ok(guideProfileService.getCertificationCount(id));
    }

   /* @Operation(summary = "Broj jezika koje govori vodic")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Broj jezika"),
            @ApiResponse(responseCode = "404", description = "Vodic nije pronadjen")
    })
    @GetMapping("/{id}/languages")
    public ResponseEntity<Integer> languageCount(
            @Parameter(description = "ID vodica") @PathVariable Long id
    ) {
        return ResponseEntity.ok(guideProfileService.getLanguageCount(id));
    }*/

    @Operation(summary = "Top 3 vodica po oceni")
    @ApiResponse(responseCode = "200", description = "Lista top vodica")
    @GetMapping("/top-rated")
    public ResponseEntity<List<GuideProfileResponseDTO>> topRated() {
        return ResponseEntity.ok(guideProfileService.getTopRated());
    }

    @Operation(summary = "Kreiranje novog vodica")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Vodic uspesno kreiran"),
            @ApiResponse(responseCode = "400", description = "Nevalidni ulazni podaci")
    })
    @PostMapping
    public ResponseEntity<GuideProfileResponseDTO> create(
            @Valid @RequestBody GuideProfileRequestDTO dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(guideProfileService.create(dto));
    }

    @Operation(summary = "Preuzimanje svih vodica")
    @ApiResponse(responseCode = "200", description = "Lista svih vodica")
    @GetMapping
    public ResponseEntity<List<GuideProfileResponseDTO>> getAll() {
        return ResponseEntity.ok(guideProfileService.getAll());
    }

    @Operation(summary = "Preuzimanje vodica po ID-u")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vodic pronadjen"),
            @ApiResponse(responseCode = "404", description = "Vodic nije pronadjen")
    })
    @GetMapping("/{id}")
    public ResponseEntity<GuideProfileResponseDTO> getById(
            @Parameter(description = "ID vodica") @PathVariable Long id
    ) {
        return ResponseEntity.ok(guideProfileService.getById(id));
    }

    @Operation(summary = "Izmena vodica")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vodic uspesno izmenjen"),
            @ApiResponse(responseCode = "400", description = "Nevalidni ulazni podaci"),
            @ApiResponse(responseCode = "404", description = "Vodic nije pronadjen")
    })
    @PutMapping("/{id}")
    public ResponseEntity<GuideProfileResponseDTO> update(
            @Parameter(description = "ID vodica") @PathVariable Long id,
            @Valid @RequestBody GuideProfileRequestDTO dto
    ) {
        return ResponseEntity.ok(guideProfileService.update(id, dto));
    }

    @Operation(summary = "Brisanje vodica")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Vodic uspesno obrisan"),
            @ApiResponse(responseCode = "404", description = "Vodic nije pronadjen")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID vodica") @PathVariable Long id
    ) {
        guideProfileService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Vodici sa aktivnim sertifikatima")
    @ApiResponse(responseCode = "200", description = "Lista vodica koji imaju aktivne sertifikate")
    @GetMapping("/active-certifications")
    public ResponseEntity<List<GuideProfileResponseDTO>> getWithActiveCertifications() {
        return ResponseEntity.ok(guideProfileService.getGuidesWithActiveCertifications());
    }
}