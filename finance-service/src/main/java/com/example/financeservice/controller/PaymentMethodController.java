package com.example.financeservice.controller;

import com.example.financeservice.dto.request.PaymentMethodDTO;
import com.example.financeservice.service.PaymentMethodService;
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
@RequestMapping("/api/payment-methods")
@RequiredArgsConstructor
@Tag(name = "Nacini placanja", description = "Endpointi za upravljanje nacinima placanja")
public class PaymentMethodController {

    private final PaymentMethodService paymentMethodService;

    @GetMapping
    @Operation(summary = "Preuzmi sve nacine placanja", description = "Vraca listu svih nacina placanja")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzeti nacini placanja")
    public ResponseEntity<List<PaymentMethodDTO>> getAll() {
        return ResponseEntity.ok(paymentMethodService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Preuzmi nacin placanja po ID-u", description = "Vraca pojedinacni nacin placanja")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzet nacin placanja")
    @ApiResponse(responseCode = "404", description = "Nacin placanja nije pronadjen")
    public ResponseEntity<PaymentMethodDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentMethodService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Kreiraj novi nacin placanja", description = "Kreira novi nacin placanja")
    @ApiResponse(responseCode = "201", description = "Nacin placanja uspesno kreiran")
    public ResponseEntity<PaymentMethodDTO> create(@Valid @RequestBody PaymentMethodDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentMethodService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Azuriraj nacin placanja", description = "Azurira postojeci nacin placanja")
    @ApiResponse(responseCode = "200", description = "Nacin placanja uspesno azuriran")
    @ApiResponse(responseCode = "404", description = "Nacin placanja nije pronadjen")
    public ResponseEntity<PaymentMethodDTO> update(@PathVariable Long id, @Valid @RequestBody PaymentMethodDTO dto) {
        return ResponseEntity.ok(paymentMethodService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Obrisi nacin placanja", description = "Trajno brise nacin placanja")
    @ApiResponse(responseCode = "204", description = "Nacin placanja uspesno obrisan")
    @ApiResponse(responseCode = "404", description = "Nacin placanja nije pronadjen")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        paymentMethodService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
