package org.example.guides.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="guides")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GuideProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    private String bio;
    private Double rating;

    @OneToMany(mappedBy ="guide", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Certification> certifications;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "guide_languages",
            joinColumns = @JoinColumn(name = "guide_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id")
    )
    private List<Language> languages;
}