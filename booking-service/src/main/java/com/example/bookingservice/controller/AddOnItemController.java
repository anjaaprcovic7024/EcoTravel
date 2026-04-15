package com.example.bookingservice.controller;

import com.example.bookingservice.dto.request.AddOnItemRequestDTO;
import com.example.bookingservice.dto.response.AddOnItemDTO;
import com.example.bookingservice.service.AddOnItemService;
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
@RequestMapping("/api/add-on-items")
@RequiredArgsConstructor
@Tag(name = "Dodatne usluge", description = "Endpointi za upravljanje dodatnim uslugama")
public class AddOnItemController {

    private final AddOnItemService addOnItemService;

    @GetMapping
    @Operation(summary = "Preuzmi sve dodatne usluge", description = "Vraca listu svih dodatnih usluga")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzete dodatne usluge")
    public ResponseEntity<List<AddOnItemDTO>> getAll() {
        return ResponseEntity.ok(addOnItemService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Preuzmi dodatnu uslugu po ID-u", description = "Vraca pojedinacnu dodatnu uslugu")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzeta dodatna usluga")
    @ApiResponse(responseCode = "404", description = "Dodatna usluga nije pronadjena")
    public ResponseEntity<AddOnItemDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(addOnItemService.getById(id));
    }

    @GetMapping("/booking/{bookingId}")
    @Operation(summary = "Preuzmi dodatne usluge po rezervaciji", description = "Vraca sve dodatne usluge za odredjenu rezervaciju")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzete dodatne usluge")
    @ApiResponse(responseCode = "404", description = "Rezervacija nije pronadjena")
    public ResponseEntity<List<AddOnItemDTO>> getByBookingId(@PathVariable Long bookingId) {
        return ResponseEntity.ok(addOnItemService.getByBookingId(bookingId));
    }

    @PostMapping
    @Operation(summary = "Kreiraj novu dodatnu uslugu", description = "Dodaje novu dodatnu uslugu rezervaciji")
    @ApiResponse(responseCode = "201", description = "Dodatna usluga uspesno kreirana")
    @ApiResponse(responseCode = "404", description = "Rezervacija nije pronadjena")
    public ResponseEntity<AddOnItemDTO> create(@Valid @RequestBody AddOnItemRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(addOnItemService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Azuriraj dodatnu uslugu", description = "Azurira postojecu dodatnu uslugu")
    @ApiResponse(responseCode = "200", description = "Dodatna usluga uspesno azurirana")
    @ApiResponse(responseCode = "404", description = "Dodatna usluga ili rezervacija nije pronadjena")
    public ResponseEntity<AddOnItemDTO> update(@PathVariable Long id, @Valid @RequestBody AddOnItemRequestDTO dto) {
        return ResponseEntity.ok(addOnItemService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Obrisi dodatnu uslugu", description = "Trajno brise dodatnu uslugu")
    @ApiResponse(responseCode = "204", description = "Dodatna usluga uspesno obrisana")
    @ApiResponse(responseCode = "404", description = "Dodatna usluga nije pronadjena")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        addOnItemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
