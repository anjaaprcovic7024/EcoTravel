package com.example.financeservice.controller;

import com.example.financeservice.dto.request.TaxRateRequestDTO;
import com.example.financeservice.dto.response.TaxRateDTO;
import com.example.financeservice.service.TaxRateService;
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
@RequestMapping("/api/tax-rates")
@RequiredArgsConstructor
@Tag(name = "Poreske stope", description = "Endpointi za upravljanje poreskim stopama")
public class TaxRateController {

    private final TaxRateService taxRateService;

    @GetMapping
    @Operation(summary = "Preuzmi sve poreske stope", description = "Vraca listu svih poreskih stopa")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzete poreske stope")
    public ResponseEntity<List<TaxRateDTO>> getAll() {
        return ResponseEntity.ok(taxRateService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Preuzmi poresku stopu po ID-u", description = "Vraca pojedinacnu poresku stopu")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzeta poreska stopa")
    @ApiResponse(responseCode = "404", description = "Poreska stopa nije pronadjena")
    public ResponseEntity<TaxRateDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(taxRateService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Kreiraj novu poresku stopu", description = "Kreira novu poresku stopu")
    @ApiResponse(responseCode = "201", description = "Poreska stopa uspesno kreirana")
    public ResponseEntity<TaxRateDTO> create(@Valid @RequestBody TaxRateRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taxRateService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Azuriraj poresku stopu", description = "Azurira postojecu poresku stopu")
    @ApiResponse(responseCode = "200", description = "Poreska stopa uspesno azurirana")
    @ApiResponse(responseCode = "404", description = "Poreska stopa nije pronadjena")
    public ResponseEntity<TaxRateDTO> update(@PathVariable Long id, @Valid @RequestBody TaxRateRequestDTO dto) {
        return ResponseEntity.ok(taxRateService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Obrisi poresku stopu", description = "Trajno brise poresku stopu")
    @ApiResponse(responseCode = "204", description = "Poreska stopa uspesno obrisana")
    @ApiResponse(responseCode = "404", description = "Poreska stopa nije pronadjena")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        taxRateService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
