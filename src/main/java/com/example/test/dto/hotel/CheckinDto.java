package com.example.test.dto.hotel;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class CheckinDto {
    @JsonProperty("checkin_start")
    private String checkinStart;
    @JsonProperty("checkin_end")
    private String checkinEnd;
    private String checkout;
    @JsonProperty("special_instructions")
    private String specialInstructions;
    @JsonProperty("instructions")
    private List<InstructionDto> instructions;
}
