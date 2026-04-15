package org.example.adventures.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="time_slots")
@Data @NoArgsConstructor @AllArgsConstructor
public class TimeSlot {

    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "start_time")
    private LocalDateTime startTime;
    @Column (name = "end_time")
    private LocalDateTime endTime;
    @Column (name = "max_participants")
    private Integer maxParticipants;
    @Column (name = "current_occupancy")
    private Integer currentOccupancy;

    @ManyToOne @JoinColumn(name="adventure_id") @JsonIgnore
    private Adventure adventure;

}
