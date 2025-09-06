package com.example.test.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "hotel_translations",
        uniqueConstraints = @UniqueConstraint(columnNames = {"hotel_id", "language"}))
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class HotelTranslation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String language;
    private String hotelName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String markdownDescription;

    @Column(columnDefinition = "TEXT")
    private String importantInfo;

    @Embedded
    private Address address;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;
}
