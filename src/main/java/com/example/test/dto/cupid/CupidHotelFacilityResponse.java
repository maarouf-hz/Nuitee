package com.example.test.dto.cupid;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CupidHotelFacilityResponse {
    @JsonProperty("facility_id")
    private Long facilityId;
    @JsonProperty("name")
    private String facility;
}
