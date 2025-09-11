package com.example.test.dto.hotel;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class InstructionDto {
    @JsonProperty("instruction")
    private String instruction;
}
