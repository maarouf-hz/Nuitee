package com.example.test.repository;

import com.example.test.entity.FacilityTranslation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface FacilityTranslationRepository extends JpaRepository<FacilityTranslation, Long> {
    Optional<FacilityTranslation> findByFacility_FacilityIdAndLanguage(Long facilityId, String language);
    List<FacilityTranslation> findByFacility_FacilityIdIn(Set<Long> facilityIds);
    List<FacilityTranslation> findByLanguage(String language);
}