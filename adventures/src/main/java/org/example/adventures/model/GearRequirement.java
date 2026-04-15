package org.example.adventures.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="gear_requirements")
@Data @NoArgsConstructor @AllArgsConstructor
public class GearRequirement {

    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "item_name")
    private String itemName;
    @Column (name = "is_mandatory")
    private Boolean isMandatory;

    @ManyToOne @JoinColumn(name="adventure_id") @JsonIgnore
    private Adventure adventure;
}
