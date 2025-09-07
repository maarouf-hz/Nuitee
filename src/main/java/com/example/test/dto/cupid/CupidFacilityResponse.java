package com.example.test.dto.cupid;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class CupidFacilityResponse {
    @JsonProperty("facility_id")
    private Long facilityId;

    private String facility;
    private Integer sort;

    @JsonProperty("translation")
    private List<CupidFacilityTranslationDto> translations;
}