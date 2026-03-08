package org.example.adventures.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="adventure_reviews")
@Data @NoArgsConstructor @AllArgsConstructor
public class AdventureReview {

    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer rating;
    private String comment;
    @Column (name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne @JoinColumn(name="adventure_id") @JsonIgnore
    private Adventure adventure;

}
