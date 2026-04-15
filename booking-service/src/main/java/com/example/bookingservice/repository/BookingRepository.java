package com.example.bookingservice.repository;

import com.example.bookingservice.model.Booking;
import com.example.bookingservice.model.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("SELECT b FROM Booking b WHERE " +
           "(:status IS NULL OR b.status = :status) AND " +
           "(:guestId IS NULL OR b.guest.id = :guestId) AND " +
           "(:startDate IS NULL OR b.startDate >= :startDate) AND " +
           "(:endDate IS NULL OR b.endDate <= :endDate)")
    List<Booking> findByFilters(
            @Param("status") BookingStatus status,
            @Param("guestId") Long guestId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);

    @Query("SELECT b FROM Booking b " +
           "JOIN FETCH b.guest g " +
           "JOIN FETCH b.cancellationPolicy cp " +
           "WHERE g.email = :email")
    List<Booking> findBookingsByGuestEmail(@Param("email") String email);

    @Query("SELECT b FROM Booking b WHERE " +
           "b.unitId = :unitId AND b.status != 'CANCELLED' AND " +
           "((b.startDate <= :endDate AND b.endDate >= :startDate))")
    List<Booking> findOverlappingBookings(
            @Param("unitId") Long unitId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);
}
