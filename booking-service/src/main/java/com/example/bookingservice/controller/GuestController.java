package com.example.bookingservice.controller;

import com.example.bookingservice.dto.request.GuestDTO;
import com.example.bookingservice.service.GuestService;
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
@RequestMapping("/api/guests")
@RequiredArgsConstructor
@Tag(name = "Gosti", description = "Endpointi za upravljanje gostima")
public class GuestController {

    private final GuestService guestService;

    @GetMapping
    @Operation(summary = "Preuzmi sve goste", description = "Vraca listu svih registrovanih gostiju")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzeti gosti")
    public ResponseEntity<List<GuestDTO>> getAll() {
        return ResponseEntity.ok(guestService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Preuzmi gosta po ID-u", description = "Vraca pojedinacnog gosta na osnovu ID-a")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzet gost")
    @ApiResponse(responseCode = "404", description = "Gost nije pronadjen")
    public ResponseEntity<GuestDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(guestService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Kreiraj novog gosta", description = "Kreira novi zapis o gostu")
    @ApiResponse(responseCode = "201", description = "Gost uspesno kreiran")
    @ApiResponse(responseCode = "409", description = "Gost sa ovim emailom vec postoji")
    public ResponseEntity<GuestDTO> create(@Valid @RequestBody GuestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(guestService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Azuriraj gosta", description = "Azurira podatke o postojecem gostu")
    @ApiResponse(responseCode = "200", description = "Gost uspesno azuriran")
    @ApiResponse(responseCode = "404", description = "Gost nije pronadjen")
    @ApiResponse(responseCode = "409", description = "Gost sa ovim emailom vec postoji")
    public ResponseEntity<GuestDTO> update(@PathVariable Long id, @Valid @RequestBody GuestDTO dto) {
        return ResponseEntity.ok(guestService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Obrisi gosta", description = "Trajno brise gosta iz sistema")
    @ApiResponse(responseCode = "204", description = "Gost uspesno obrisan")
    @ApiResponse(responseCode = "404", description = "Gost nije pronadjen")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        guestService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
