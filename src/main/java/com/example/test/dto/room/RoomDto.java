package com.example.test.dto.room;

import com.example.test.dto.hotel.PhotoDto;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class RoomDto {
    @JsonProperty("id")
    private Long roomId;
    @JsonProperty("room_name")
    private String roomName;
    private String description;
    @JsonProperty("room_size_square")
    private Integer roomSizeSquare;
    @JsonProperty("room_size_unit")
    private String roomSizeUnit;
    @JsonProperty("max_adults")
    private Integer maxAdults;
    @JsonProperty("max_children")
    private Integer maxChildren;
    @JsonProperty("max_occupancy")
    private Integer maxOccupancy;
    @JsonProperty("bed_relation")
    private String bedRelation;
    @JsonProperty("bed_types")
    private List<BedTypeDto> bedTypes;
    @JsonProperty("room_amenities")
    private List<RoomAmenityDto> roomAmenities;
    private List<PhotoDto> photos;
    private List<RoomViewDto> views;
}
