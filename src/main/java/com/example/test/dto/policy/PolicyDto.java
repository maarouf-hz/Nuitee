package com.example.test.dto.policy;

import lombok.Data;

@Data
public class PolicyDto {
    private String policyType;
    private String name;
    private String description;
    private String childAllowed;
    private String petsAllowed;
    private String parking;
}
