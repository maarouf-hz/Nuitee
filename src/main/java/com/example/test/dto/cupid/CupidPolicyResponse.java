package com.example.test.dto.cupid;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CupidPolicyResponse {
    @JsonProperty("policy_type")
    private String policyType;
    private String name;
    private String description;
    @JsonProperty("child_allowed")
    private String childAllowed;
    @JsonProperty("pets_allowed")
    private String petsAllowed;
    private String parking;
}
