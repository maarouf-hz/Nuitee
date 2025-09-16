package com.example.test.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "facilities")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Facility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private Long facilityId; // comes from Cupid API

    private String facility;

    private Integer sort;

    @OneToMany(mappedBy = "facility", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Set<FacilityTranslation> translations = new HashSet<>();

    @ManyToMany(mappedBy = "facilities")
    @JsonBackReference
    private Set<Hotel> hotels = new HashSet<>();

}