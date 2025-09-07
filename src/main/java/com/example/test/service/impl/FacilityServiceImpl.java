package com.example.test.service.impl;

import com.example.test.client.CupidApiClient;
import com.example.test.dto.cupid.CupidFacilityResponse;
import com.example.test.dto.cupid.CupidFacilityTranslationDto;
import com.example.test.dto.facility.FacilityDto;
import com.example.test.entity.Facility;
import com.example.test.entity.FacilityTranslation;
import com.example.test.mapper.FacilityMapper;
import com.example.test.repository.FacilityRepository;
import com.example.test.repository.FacilityTranslationRepository;
import com.example.test.service.FacilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FacilityServiceImpl implements FacilityService {

    private final CupidApiClient cupidApiClient;
    private final FacilityRepository facilityRepository;
    private final FacilityTranslationRepository facilityTranslationRepository;
    private final FacilityMapper facilityMapper;

    @Transactional
    @Override
    public void syncFacilitiesFromCupid() {
        List<CupidFacilityResponse> cupidFacilities = cupidApiClient.getFacilities();

        for (CupidFacilityResponse f : cupidFacilities) {
            Facility facility = facilityRepository
                    .findByFacilityId(f.getFacilityId())
                    .map(existing -> {
                        existing.setSort(f.getSort());
                        existing.setFacility(f.getFacility());
                        return existing;
                    })
                    .orElseGet(() -> Facility.builder()
                            .facilityId(f.getFacilityId())
                            .facility(f.getFacility())
                            .sort(f.getSort())
                            .build());

            Facility saved = facilityRepository.save(facility);

            for (CupidFacilityTranslationDto t : f.getTranslations()) {
                FacilityTranslation translation = facilityTranslationRepository
                        .findByFacility_FacilityIdAndLanguage(saved.getFacilityId(), t.getLang())
                        .map(existing -> {
                            existing.setName(t.getFacility());
                            return existing;
                        })
                        .orElseGet(() -> FacilityTranslation.builder()
                                .facility(saved)
                                .language(t.getLang())
                                .name(t.getFacility())
                                .build());

                facilityTranslationRepository.save(translation);
            }
        }
    }

    @Transactional(readOnly = true)
    @Override
    public List<FacilityDto> getFacilities(String lang) {
        List<Facility> facilities = facilityRepository.findAll();

        return facilities.stream()
                .map(f -> {
                    FacilityDto dto = facilityMapper.toDto(f);
                    if (!"en".equalsIgnoreCase(lang)) {
                        facilityTranslationRepository
                                .findByFacility_FacilityIdAndLanguage(f.getFacilityId(), lang)
                                .ifPresent(tr -> dto.setFacility(tr.getName()));
                    }
                    return dto;
                })
                .toList();
    }
}
