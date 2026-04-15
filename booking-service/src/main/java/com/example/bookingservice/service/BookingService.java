package com.example.bookingservice.service;

import com.example.bookingservice.dto.request.BookingRequestDTO;
import com.example.bookingservice.dto.response.BookingResponseDTO;
import com.example.bookingservice.dto.response.BookingStatusLogDTO;
import com.example.bookingservice.dto.response.CancelBookingResponseDTO;
import com.example.bookingservice.model.*;
import com.example.bookingservice.repository.*;
import com.example.bookingservice.utils.DtoConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@RefreshScope
public class BookingService {

    private final BookingRepository bookingRepository;
    private final GuestRepository guestRepository;
    private final CancellationPolicyRepository policyRepository;
    private final BookingStatusLogRepository statusLogRepository;
    private final DtoConverter dtoConverter;

    public List<BookingResponseDTO> getAll() {
        return bookingRepository.findAll().stream()
                .map(dtoConverter::toBookingResponseDTO)
                .toList();
    }

    public BookingResponseDTO getById(Long id) {
        return bookingRepository.findById(id)
                .map(dtoConverter::toBookingResponseDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rezervacija nije pronadjena"));
    }

    public List<BookingResponseDTO> filter(BookingStatus status, Long guestId, LocalDate startDate, LocalDate endDate) {
        return bookingRepository.findByFilters(status, guestId, startDate, endDate).stream()
                .map(dtoConverter::toBookingResponseDTO)
                .toList();
    }

    @Transactional
    public BookingResponseDTO create(BookingRequestDTO dto) {
        Guest guest = guestRepository.findById(dto.getGuestId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Gost nije pronadjen"));

        CancellationPolicy policy = policyRepository.findById(dto.getPolicyId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Politika otkazivanja nije pronadjena"));

        if (dto.getStartDate().isAfter(dto.getEndDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Datum pocetka mora biti pre datuma zavrsetka");
        }

        List<Booking> overlapping = bookingRepository.findOverlappingBookings(
                dto.getUnitId(), dto.getStartDate(), dto.getEndDate());
        if (!overlapping.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Smestajna jedinica je vec rezervisana u odabranom periodu");
        }

        Booking booking = new Booking();
        booking.setUnitId(dto.getUnitId());
        booking.setUnitType(dto.getUnitType());
        booking.setGuest(guest);
        booking.setCancellationPolicy(policy);
        booking.setStartDate(dto.getStartDate());
        booking.setEndDate(dto.getEndDate());
        booking.setTotalPrice(dto.getTotalPrice());
        booking.setStatus(BookingStatus.PENDING);

        Booking saved = bookingRepository.save(booking);

        logStatusChange(saved, null, BookingStatus.PENDING);

        return dtoConverter.toBookingResponseDTO(saved);
    }

    @Transactional
    public BookingResponseDTO update(Long id, BookingRequestDTO dto) {
        Booking existing = bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rezervacija nije pronadjena"));

        if (existing.getStatus() == BookingStatus.CANCELLED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nije moguce azurirati otkazanu rezervaciju");
        }

        if (dto.getStartDate().isAfter(dto.getEndDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Datum pocetka mora biti pre datuma zavrsetka");
        }

        Guest guest = guestRepository.findById(dto.getGuestId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Gost nije pronadjen"));

        CancellationPolicy policy = policyRepository.findById(dto.getPolicyId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Politika otkazivanja nije pronadjena"));

        List<Booking> overlapping = bookingRepository.findOverlappingBookings(
                dto.getUnitId(), dto.getStartDate(), dto.getEndDate());
        overlapping.removeIf(b -> b.getId().equals(id));
        if (!overlapping.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Smestajna jedinica je vec rezervisana u odabranom periodu");
        }

        existing.setUnitId(dto.getUnitId());
        existing.setUnitType(dto.getUnitType());
        existing.setGuest(guest);
        existing.setCancellationPolicy(policy);
        existing.setStartDate(dto.getStartDate());
        existing.setEndDate(dto.getEndDate());
        existing.setTotalPrice(dto.getTotalPrice());

        return dtoConverter.toBookingResponseDTO(bookingRepository.save(existing));
    }

    @Transactional
    public BookingResponseDTO confirm(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rezervacija nije pronadjena"));

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Samo rezervacije na cekanju mogu biti potvrdjene");
        }

        BookingStatus oldStatus = booking.getStatus();
        booking.setStatus(BookingStatus.CONFIRMED);
        Booking saved = bookingRepository.save(booking);

        logStatusChange(saved, oldStatus, BookingStatus.CONFIRMED);

        return dtoConverter.toBookingResponseDTO(saved);
    }

    @Transactional
    public CancelBookingResponseDTO cancel(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rezervacija nije pronadjena"));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rezervacija je vec otkazana");
        }

        BigDecimal refundPercentage = booking.getCancellationPolicy().getRefundPercentage();
        BigDecimal refundAmount = booking.getTotalPrice()
                .multiply(refundPercentage)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        BookingStatus oldStatus = booking.getStatus();
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);

        logStatusChange(booking, oldStatus, BookingStatus.CANCELLED);

        CancelBookingResponseDTO response = new CancelBookingResponseDTO();
        response.setBookingId(booking.getId());
        response.setOriginalPrice(booking.getTotalPrice());
        response.setRefundPercentage(refundPercentage);
        response.setRefundAmount(refundAmount);
        response.setMessage("Rezervacija je uspesno otkazana. Povrat: " + refundAmount + " EUR");

        return response;
    }

    @Transactional
    public void delete(Long id) {
        if (!bookingRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rezervacija nije pronadjena");
        }
        bookingRepository.deleteById(id);
    }

    public List<BookingStatusLogDTO> getStatusHistory(Long bookingId) {
        if (!bookingRepository.existsById(bookingId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rezervacija nije pronadjena");
        }
        return statusLogRepository.findByBookingIdOrderByChangedAtDesc(bookingId).stream()
                .map(dtoConverter::toBookingStatusLogDTO)
                .toList();
    }

    public List<BookingResponseDTO> getByGuestEmail(String email) {
        return bookingRepository.findBookingsByGuestEmail(email).stream()
                .map(dtoConverter::toBookingResponseDTO)
                .toList();
    }

    private void logStatusChange(Booking booking, BookingStatus oldStatus, BookingStatus newStatus) {
        BookingStatusLog log = new BookingStatusLog();
        log.setBooking(booking);
        log.setOldStatus(oldStatus);
        log.setNewStatus(newStatus);
        statusLogRepository.save(log);
    }
}
