package com.example.bookingservice.repository;

import com.example.bookingservice.model.AddOnItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddOnItemRepository extends JpaRepository<AddOnItem, Long> {
    List<AddOnItem> findByBookingId(Long bookingId);
}
