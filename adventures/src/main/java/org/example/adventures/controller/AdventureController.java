package org.example.adventures.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.adventures.dto.AdventureRequestDTO;
import org.example.adventures.dto.AdventureResponseDTO;
import org.example.adventures.service.AdventureService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adventures")
@RequiredArgsConstructor
@Tag(name = "Avanture", description = "Upravljanje avanturama")
public class AdventureController {

    private final AdventureService adventureService;

    @Operation(summary = "Filtriranje avantura", description = "Filtrira avanture po tezini i/ili maksimalnoj ceni")
    @ApiResponse(responseCode = "200", description = "Lista filtriranih avantura")
    @GetMapping("/filter")
    public ResponseEntity<List<AdventureResponseDTO>> filter(
            @Parameter(description = "Nivo tezine (LAKA, SREDNJA, TESKA)")
            @RequestParam(required = false) String difficulty,
            @Parameter(description = "Maksimalna cena u dinarima")
            @RequestParam(required = false) Double maxPrice
    ) {
        return ResponseEntity.ok(adventureService.filter(difficulty, maxPrice));
    }

    @Operation(summary = "Prosecna ocena avanture")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Prosecna ocena"),
            @ApiResponse(responseCode = "404", description = "Avantura nije pronadjena")
    })
    @GetMapping("/{id}/average-rating")
    public ResponseEntity<Double> averageRating(
            @Parameter(description = "ID avanture") @PathVariable Long id
    ) {
        return ResponseEntity.ok(adventureService.getAverageRating(id));
    }

    @Operation(summary = "Slobodna mesta za avanture")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Broj slobodnih mesta"),
            @ApiResponse(responseCode = "404", description = "Avantura nije pronadjena")
    })
    @GetMapping("/{id}/available-spots")
    public ResponseEntity<Integer> availableSpots(
            @Parameter(description = "ID avanture") @PathVariable Long id
    ) {
        return ResponseEntity.ok(adventureService.getAvailableSpots(id));
    }

    @Operation(summary = "Kreiranje nove avanture")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Avantura uspesno kreirana"),
            @ApiResponse(responseCode = "400", description = "Nevalidni ulazni podaci"),
            @ApiResponse(responseCode = "404", description = "Kategorija nije pronadjena")
    })
    @PostMapping
    public ResponseEntity<AdventureResponseDTO> create(
            @Valid @RequestBody AdventureRequestDTO dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adventureService.create(dto));
    }

    @Operation(summary = "Preuzimanje svih avantura")
    @ApiResponse(responseCode = "200", description = "Lista svih avantura")
    @GetMapping
    public ResponseEntity<List<AdventureResponseDTO>> getAll() {
        return ResponseEntity.ok(adventureService.getAll());
    }

    @Operation(summary = "Preuzimanje avanture po ID-u")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Avantura pronadjena"),
            @ApiResponse(responseCode = "404", description = "Avantura nije pronadjena")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AdventureResponseDTO> getById(
            @Parameter(description = "ID avanture") @PathVariable Long id
    ) {
        return ResponseEntity.ok(adventureService.getById(id));
    }

    @Operation(summary = "Izmena avanture")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Avantura uspesno izmenjena"),
            @ApiResponse(responseCode = "400", description = "Nevalidni ulazni podaci"),
            @ApiResponse(responseCode = "404", description = "Avantura ili kategorija nisu pronadjeni")
    })
    @PutMapping("/{id}")
    public ResponseEntity<AdventureResponseDTO> update(
            @Parameter(description = "ID avanture") @PathVariable Long id,
            @Valid @RequestBody AdventureRequestDTO dto
    ) {
        return ResponseEntity.ok(adventureService.update(id, dto));
    }

    @Operation(summary = "Brisanje avanture")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Avantura uspesno obrisana"),
            @ApiResponse(responseCode = "404", description = "Avantura nije pronadjena")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID avanture") @PathVariable Long id
    ) {
        adventureService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Filtrirane i rangirane avanture")
    @GetMapping("/ranked")
    public ResponseEntity<List<AdventureResponseDTO>> filteredAndRanked(
            @RequestParam(required = false) String difficulty,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(defaultValue = "byPriceAsc") String sortBy
    ) {
        return ResponseEntity.ok(adventureService.getFilteredAndRanked(difficulty, maxPrice, sortBy));
    }

    @Operation(summary = "Avanture filtrirane po minimalnoj proseCnoj oceni")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista avantura"),
            @ApiResponse(responseCode = "400", description = "Nevalidna ocena"),
            @ApiResponse(responseCode = "404", description = "Nema rezultata")
    })
    @GetMapping("/by-rating")
    public ResponseEntity<List<AdventureResponseDTO>> getByMinRating(
            @Parameter(description = "Minimalna prosecan ocena (0-5)")
            @RequestParam Double minAvgRating
    ) {
        return ResponseEntity.ok(adventureService.getByMinAverageRating(minAvgRating));
    }
}