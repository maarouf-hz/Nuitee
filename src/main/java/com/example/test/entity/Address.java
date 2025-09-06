package com.example.test.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Address {
    private String address;
    private String city;
    private String state;
    private String country;
    private String postalCode;
}
