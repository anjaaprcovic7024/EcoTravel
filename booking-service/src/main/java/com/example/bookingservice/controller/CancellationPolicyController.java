package com.example.bookingservice.controller;

import com.example.bookingservice.dto.request.CancellationPolicyRequestDTO;
import com.example.bookingservice.dto.response.CancellationPolicyDTO;
import com.example.bookingservice.service.CancellationPolicyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cancellation-policies")
@RequiredArgsConstructor
@Tag(name = "Politike otkazivanja", description = "Endpointi za upravljanje politikama otkazivanja")
public class CancellationPolicyController {

    private final CancellationPolicyService policyService;

    @GetMapping
    @Operation(summary = "Preuzmi sve politike otkazivanja", description = "Vraca listu svih politika otkazivanja")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzete politike")
    public ResponseEntity<List<CancellationPolicyDTO>> getAll() {
        return ResponseEntity.ok(policyService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Preuzmi politiku po ID-u", description = "Vraca pojedinacnu politiku otkazivanja")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzeta politika")
    @ApiResponse(responseCode = "404", description = "Politika nije pronadjena")
    public ResponseEntity<CancellationPolicyDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(policyService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Kreiraj novu politiku otkazivanja", description = "Kreira novu politiku sa definisanim procentom povrata")
    @ApiResponse(responseCode = "201", description = "Politika uspesno kreirana")
    public ResponseEntity<CancellationPolicyDTO> create(@Valid @RequestBody CancellationPolicyRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(policyService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Azuriraj politiku otkazivanja", description = "Azurira postojecu politiku")
    @ApiResponse(responseCode = "200", description = "Politika uspesno azurirana")
    @ApiResponse(responseCode = "404", description = "Politika nije pronadjena")
    public ResponseEntity<CancellationPolicyDTO> update(@PathVariable Long id, @Valid @RequestBody CancellationPolicyRequestDTO dto) {
        return ResponseEntity.ok(policyService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Obrisi politiku otkazivanja", description = "Trajno brise politiku")
    @ApiResponse(responseCode = "204", description = "Politika uspesno obrisana")
    @ApiResponse(responseCode = "404", description = "Politika nije pronadjena")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        policyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
