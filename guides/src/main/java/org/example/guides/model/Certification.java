package org.example.guides.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name="certifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Certification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Column(name = "issuing_body")
    private String issuingBody;
    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @ManyToOne @JoinColumn(name="guide_id") @JsonIgnore
    private GuideProfile guide;
}
