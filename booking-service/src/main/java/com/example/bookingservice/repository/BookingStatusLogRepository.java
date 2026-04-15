package com.example.bookingservice.repository;

import com.example.bookingservice.model.BookingStatusLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingStatusLogRepository extends JpaRepository<BookingStatusLog, Long> {
    List<BookingStatusLog> findByBookingIdOrderByChangedAtDesc(Long bookingId);
}
