package org.example.adventures.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.adventures.dto.GuideProfileDTO;
import org.example.adventures.service.GuideIntegrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adventures/guides")
@RequiredArgsConstructor
@Tag(name = "Integracija sa Guides servisom", description = "Pozivi ka Guides mikroservisu")
public class GuideIntegrationController {

    private final GuideIntegrationService guideIntegrationService;

    @Operation(summary = "Svi vodici")
    @ApiResponse(responseCode = "200", description = "Lista vodica ili prazan niz ako je servis nedostupan")
    @GetMapping
    public ResponseEntity<List<GuideProfileDTO>> getAllGuides() {
        return ResponseEntity.ok(guideIntegrationService.getAllGuides());
    }

    @Operation(summary = "Vodic po ID-u")
    @GetMapping("/{id}")
    public ResponseEntity<GuideProfileDTO> getGuideById(
            @Parameter(description = "ID vodica") @PathVariable Long id
    ) {
        return ResponseEntity.ok(guideIntegrationService.getGuideById(id));
    }

    @Operation(summary = "Filtriranje vodica po oceni")
    @GetMapping("/filter")
    public ResponseEntity<List<GuideProfileDTO>> filterGuides(
            @Parameter(description = "Minimalna ocena") @RequestParam(required = false) Double minRating
    ) {
        return ResponseEntity.ok(guideIntegrationService.filterGuidesByRating(minRating));
    }

    @Operation(summary = "Top 3 vodica po oceni")
    @GetMapping("/top-rated")
    public ResponseEntity<List<GuideProfileDTO>> getTopRated() {
        return ResponseEntity.ok(guideIntegrationService.getTopRatedGuides());
    }

    @Operation(summary = "Broj sertifikata vodica")
    @GetMapping("/{id}/certifications")
    public ResponseEntity<Integer> getCertificationCount(
            @Parameter(description = "ID vodica") @PathVariable Long id
    ) {
        return ResponseEntity.ok(guideIntegrationService.getCertificationCount(id));
    }
}