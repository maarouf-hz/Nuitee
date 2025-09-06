package com.example.test.dto.hotel;

import lombok.Data;

@Data
public class AddressDto {
    private String address;
    private String city;
    private String state;
    private String country;
    private String postalCode;
}
