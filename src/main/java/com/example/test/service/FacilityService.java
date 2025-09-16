package com.example.test.service;

import com.example.test.dto.facility.FacilityDto;
import com.example.test.entity.Facility;

import java.util.List;

public interface FacilityService {
    void syncFacilitiesFromCupid();
    List<FacilityDto> getFacilities(String lang);
    public Facility findOrCreate(Long facilityId, String facilityName, Integer sort);
}
