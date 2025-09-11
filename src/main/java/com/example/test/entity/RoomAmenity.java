package com.example.test.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Data
public class RoomAmenity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // or AUTO, depending on DB
    private Long id;

    private Long amenitiesId;

    private String name;
    private Integer sort;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Room room;
}

