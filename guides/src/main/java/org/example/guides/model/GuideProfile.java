package org.example.guides.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name="guides")
@Getter
@Setter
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
    private String email;
    private String phone;

    @OneToMany(mappedBy ="guide", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Certification> certifications;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "guide_languages",
            joinColumns = @JoinColumn(name = "guide_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id")
    )
    private List<Language> languages;
}