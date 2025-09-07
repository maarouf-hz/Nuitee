package com.example.test.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "facility_translations",
        uniqueConstraints = @UniqueConstraint(columnNames = {"facility_id", "language"})
)
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class FacilityTranslation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String language;

    @Column(name = "facility")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "facility_id", nullable = false)
    private Facility facility;
}
