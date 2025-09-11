package com.example.test.dto.room;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class BedTypeDto {
    private Integer quantity;
    @JsonProperty("bed_type")
    private String bedType;
    @JsonProperty("bed_size")
    private String bedSize;
}