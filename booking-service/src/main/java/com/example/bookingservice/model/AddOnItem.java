package com.example.bookingservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "add_on_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddOnItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @Column(name = "service_name", nullable = false)
    private String serviceName;

    @Column(nullable = false)
    private BigDecimal price;
}
