package com.example.test.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Data
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String policyType;
    private String name;
    private String description;
    private String childAllowed;
    private String petsAllowed;
    private String parking;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Hotel hotel;
}
