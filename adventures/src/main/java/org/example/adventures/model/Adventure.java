package org.example.adventures.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="adventures")
@Data @NoArgsConstructor @AllArgsConstructor
public class Adventure {

    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    @Column (name = "difficulty_level")
    private String difficultyLevel;
    @Column (name = "base_price")
    private Double basePrice;

    @OneToMany(mappedBy = "adventure", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<AdventureReview> reviews;

    @OneToMany(mappedBy = "adventure", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<GearRequirement> gearRequirements;

    @OneToMany(mappedBy = "adventure", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<TimeSlot> timeSlots;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private AdventureCategory category;


}
