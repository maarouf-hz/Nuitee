package com.example.test.dto.room;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class RoomViewDto {
    @JsonProperty("id")
    private Long viewId;
    private String view;
}