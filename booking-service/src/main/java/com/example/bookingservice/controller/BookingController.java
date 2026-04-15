package com.example.bookingservice.controller;

import com.example.bookingservice.dto.request.BookingRequestDTO;
import com.example.bookingservice.dto.response.BookingResponseDTO;
import com.example.bookingservice.dto.response.BookingStatusLogDTO;
import com.example.bookingservice.dto.response.CancelBookingResponseDTO;
import com.example.bookingservice.model.BookingStatus;
import com.example.bookingservice.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@Tag(name = "Rezervacije", description = "Endpointi za upravljanje rezervacijama")
public class BookingController {

    private final BookingService bookingService;

    @GetMapping
    @Operation(summary = "Preuzmi sve rezervacije", description = "Vraca listu svih rezervacija")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzete rezervacije")
    public ResponseEntity<List<BookingResponseDTO>> getAll() {
        return ResponseEntity.ok(bookingService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Preuzmi rezervaciju po ID-u", description = "Vraca pojedinacnu rezervaciju na osnovu ID-a")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzeta rezervacija")
    @ApiResponse(responseCode = "404", description = "Rezervacija nije pronadjena")
    public ResponseEntity<BookingResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getById(id));
    }

    @GetMapping("/filter")
    @Operation(summary = "Filtriraj rezervacije", description = "Filtriranje rezervacija po statusu, gostu i opsegu datuma")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzete filtrirane rezervacije")
    public ResponseEntity<List<BookingResponseDTO>> filter(
            @Parameter(description = "Filtriraj po statusu rezervacije")
            @RequestParam(required = false) BookingStatus status,
            @Parameter(description = "Filtriraj po ID-u gosta")
            @RequestParam(required = false) Long guestId,
            @Parameter(description = "Filtriraj po datumu pocetka (od)")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @Parameter(description = "Filtriraj po datumu zavrsetka (do)")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(bookingService.filter(status, guestId, startDate, endDate));
    }

    @PostMapping
    @Operation(summary = "Kreiraj novu rezervaciju", description = "Kreira novu rezervaciju sa statusom PENDING")
    @ApiResponse(responseCode = "201", description = "Rezervacija uspesno kreirana")
    @ApiResponse(responseCode = "404", description = "Gost ili politika otkazivanja nije pronadjena")
    public ResponseEntity<BookingResponseDTO> create(@Valid @RequestBody BookingRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Azuriraj rezervaciju", description = "Azurira postojecu rezervaciju")
    @ApiResponse(responseCode = "200", description = "Rezervacija uspesno azurirana")
    @ApiResponse(responseCode = "404", description = "Rezervacija nije pronadjena")
    @ApiResponse(responseCode = "400", description = "Nije moguce azurirati otkazanu rezervaciju")
    public ResponseEntity<BookingResponseDTO> update(@PathVariable Long id, @Valid @RequestBody BookingRequestDTO dto) {
        return ResponseEntity.ok(bookingService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Obrisi rezervaciju", description = "Trajno brise rezervaciju")
    @ApiResponse(responseCode = "204", description = "Rezervacija uspesno obrisana")
    @ApiResponse(responseCode = "404", description = "Rezervacija nije pronadjena")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookingService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/confirm")
    @Operation(summary = "Potvrdi rezervaciju", description = "Menja status rezervacije iz PENDING u CONFIRMED")
    @ApiResponse(responseCode = "200", description = "Rezervacija uspesno potrdjena")
    @ApiResponse(responseCode = "404", description = "Rezervacija nije pronadjena")
    @ApiResponse(responseCode = "400", description = "Samo rezervacije na cekanju mogu biti potvrdjene")
    public ResponseEntity<BookingResponseDTO> confirm(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.confirm(id));
    }

    @PostMapping("/{id}/cancel")
    @Operation(summary = "Otkazi rezervaciju", description = "Otkazuje rezervaciju i izracunava povrat na osnovu politike otkazivanja")
    @ApiResponse(responseCode = "200", description = "Rezervacija uspesno otkazana sa izracunatim povratom")
    @ApiResponse(responseCode = "404", description = "Rezervacija nije pronadjena")
    @ApiResponse(responseCode = "400", description = "Rezervacija je vec otkazana")
    public ResponseEntity<CancelBookingResponseDTO> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.cancel(id));
    }

    @GetMapping("/{id}/status-history")
    @Operation(summary = "Preuzmi istoriju statusa", description = "Vraca listu svih promena statusa rezervacije")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzeta istorija statusa")
    @ApiResponse(responseCode = "404", description = "Rezervacija nije pronadjena")
    public ResponseEntity<List<BookingStatusLogDTO>> getStatusHistory(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getStatusHistory(id));
    }

    @GetMapping("/by-email")
    @Operation(summary = "Preuzmi rezervacije po email-u gosta", description = "JOIN upit - vraca sve rezervacije za gosta sa datim email-om")
    @ApiResponse(responseCode = "200", description = "Uspesno preuzete rezervacije")
    public ResponseEntity<List<BookingResponseDTO>> getByGuestEmail(
            @Parameter(description = "Email adresa gosta") @RequestParam String email) {
        return ResponseEntity.ok(bookingService.getByGuestEmail(email));
    }

}
