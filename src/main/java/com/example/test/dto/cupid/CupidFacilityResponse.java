package com.example.test.dto.cupid;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class CupidFacilityResponse {
    @JsonProperty("facility_id")
    private Long facilityId;
    @JsonProperty("facility")
    private String facility;
    @JsonProperty("sort")
    private Integer sort;

    @JsonProperty("translation")
    private List<CupidFacilityTranslationDto> translations;
}