package com.example.test.dto.facility;

import lombok.Data;

import java.io.Serializable;

@Data
public class FacilityDto implements Serializable {
    private Long facilityId;
    private String facility;
    private Integer sort;
}
