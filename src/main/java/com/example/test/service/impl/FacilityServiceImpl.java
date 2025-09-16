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

import java.util.*;
import java.util.stream.Collectors;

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
        if (cupidFacilities.isEmpty()) return;

        Set<Long> facilityIds = cupidFacilities.stream()
                .map(CupidFacilityResponse::getFacilityId)
                .collect(Collectors.toSet());
        Map<Long, Facility> existingFacilities = facilityRepository
                .findByFacilityIdIn(facilityIds)
                .stream()
                .collect(Collectors.toMap(Facility::getFacilityId, f -> f));

        List<Facility> facilitiesToSave = new ArrayList<>();
        List<FacilityTranslation> translationsToSave = new ArrayList<>();

        Map<String, FacilityTranslation> existingTranslations = facilityTranslationRepository
                .findByFacility_FacilityIdIn(facilityIds)
                .stream()
                .collect(Collectors.toMap(
                        t -> t.getFacility().getFacilityId() + "_" + t.getLanguage(),
                        t -> t
                ));

        for (CupidFacilityResponse f : cupidFacilities) {
            Facility facility = existingFacilities.getOrDefault(f.getFacilityId(),
                    Facility.builder()
                            .facilityId(f.getFacilityId())
                            .build());

            facility.setFacility(f.getFacility());
            facility.setSort(f.getSort());
            facilitiesToSave.add(facility);

            for (CupidFacilityTranslationDto t : f.getTranslations()) {
                String key = f.getFacilityId() + "_" + t.getLang();
                FacilityTranslation translation = existingTranslations.getOrDefault(key,
                        FacilityTranslation.builder()
                                .facility(facility)
                                .language(t.getLang())
                                .build());

                translation.setName(t.getFacility());
                translationsToSave.add(translation);
            }
        }

        facilityRepository.saveAll(facilitiesToSave);
        facilityTranslationRepository.saveAll(translationsToSave);

        warmUpCache();
    }

    private void warmUpCache() {
        List<String> supportedLangs = List.of("en", "fr", "es");
        supportedLangs.forEach(this::getFacilities);
    }

    @Transactional(readOnly = true)
    @Override
    public List<FacilityDto> getFacilities(String lang) {
        List<Facility> facilities = facilityRepository.findAll();

        Map<Long, String> translationsByFacilityId = "en".equalsIgnoreCase(lang)
                ? Map.of()
                : facilityTranslationRepository.findByLanguage(lang).stream()
                .collect(Collectors.toMap(
                        tr -> tr.getFacility().getFacilityId(),
                        FacilityTranslation::getName
                ));

        return facilities.stream()
                .map(f -> {
                    FacilityDto dto = facilityMapper.toDto(f);
                    if (!"en".equalsIgnoreCase(lang)) {
                        dto.setFacility(translationsByFacilityId.getOrDefault(f.getFacilityId(), dto.getFacility()));
                    }
                    return dto;
                })
                .toList();
    }

    @Transactional
    @Override
    public Facility findOrCreate(Long facilityId, String facilityName, Integer sort) {
        return facilityRepository.findByFacilityId(facilityId)
                .orElseGet(() -> {
                    Facility newFacility = Facility.builder()
                            .facilityId(facilityId)
                            .facility(facilityName)
                            .sort(sort)
                            .build();
                    return facilityRepository.save(newFacility);
                });
    }
}
