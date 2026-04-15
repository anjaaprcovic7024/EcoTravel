package com.example.financeservice.client;

import com.example.financeservice.dto.response.BookingDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
    name = "booking-client",
    url = "${booking-service.url}",
    fallback = BookingClientFallback.class
)
public interface BookingClient {

    @GetMapping("/api/bookings/{id}")
    BookingDTO getBookingById(@PathVariable("id") Long id);

    @GetMapping("/api/bookings/filter")
    List<BookingDTO> getBookingsByGuestId(@RequestParam("guestId") Long guestId);

    @GetMapping("/api/bookings")
    List<BookingDTO> getAllBookings();
}
