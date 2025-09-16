package com.example.test.dto.room;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class RoomAmenityDto {
    @JsonProperty("amenities_id")
    private Long amenitiesId;
    private String name;
    private Integer sort;
}