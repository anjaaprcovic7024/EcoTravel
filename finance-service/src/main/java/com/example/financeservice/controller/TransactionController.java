package com.example.financeservice.controller;

import com.example.financeservice.dto.request.TransactionRequestDTO;
import com.example.financeservice.dto.response.TransactionResponseDTO;
import com.example.financeservice.service.TransactionService;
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
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@Tag(name = "Transakcije", description = "Endpointi za upravljanje transakcijama")
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    @Operation(summary = "Preuzmi sve transakcije", description = "Vraca listu svih transakcija")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzete transakcije")
    public ResponseEntity<List<TransactionResponseDTO>> getAll() {
        return ResponseEntity.ok(transactionService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Preuzmi transakciju po ID-u", description = "Vraca pojedinacnu transakciju")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzeta transakcija")
    @ApiResponse(responseCode = "404", description = "Transakcija nije pronadjena")
    public ResponseEntity<TransactionResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(transactionService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Kreiraj novu transakciju", description = "Kreira novu transakciju placanja")
    @ApiResponse(responseCode = "201", description = "Transakcija uspesno kreirana")
    @ApiResponse(responseCode = "404", description = "Faktura ili nacin placanja nije pronadjen")
    @ApiResponse(responseCode = "400", description = "Nije moguce kreirati transakciju za otkazanu fakturu ili neaktivan nacin placanja")
    public ResponseEntity<TransactionResponseDTO> create(@Valid @RequestBody TransactionRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.create(dto));
    }
}
