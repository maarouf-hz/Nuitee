package com.example.test.repository;

import com.example.test.entity.FacilityTranslation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FacilityTranslationRepository extends JpaRepository<FacilityTranslation, Long> {
    Optional<FacilityTranslation> findByFacility_FacilityIdAndLanguage(Long facilityId, String language);
}