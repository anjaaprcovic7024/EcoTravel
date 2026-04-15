package com.example.financeservice.client;

import com.example.financeservice.dto.response.BookingDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Component
public class BookingClientFallback implements BookingClient {

    @Override
    public BookingDTO getBookingById(Long id) {
        return createFallbackBooking(id);
    }

    @Override
    public List<BookingDTO> getBookingsByGuestId(Long guestId) {
        return Collections.emptyList();
    }

    @Override
    public List<BookingDTO> getAllBookings() {
        return Collections.emptyList();
    }

    public static BookingDTO createFallbackBooking(Long id) {
        BookingDTO fallback = new BookingDTO();
        fallback.setId(id);
        fallback.setUnitId(0L);
        fallback.setUnitType("STANDARD");
        fallback.setStartDate(LocalDate.now());
        fallback.setEndDate(LocalDate.now());
        fallback.setTotalPrice(BigDecimal.ZERO);
        fallback.setStatus("SERVICE_UNAVAILABLE");

        BookingDTO.GuestInfoDTO guest = new BookingDTO.GuestInfoDTO();
        guest.setId(0L);
        guest.setFirstName("N/A");
        guest.setLastName("N/A");
        guest.setEmail("fallback@local");
        guest.setGuestType("REGULAR");
        fallback.setGuest(guest);

        return fallback;
    }
}
