package com.example.test.service;

import com.example.test.dto.facility.FacilityDto;

import java.util.List;

public interface FacilityService {
    void syncFacilitiesFromCupid();
    List<FacilityDto> getFacilities(String lang);
}
