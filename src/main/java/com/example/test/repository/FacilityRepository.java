package com.example.test.repository;

import com.example.test.entity.Facility;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface FacilityRepository extends JpaRepository<Facility, Long> {
    Optional<Facility> findByFacilityId(Long facilityId);
    List<Facility> findByFacilityIdIn(Set<Long> facilityIds);
    @Query("SELECT f FROM Facility f WHERE f.facilityId IN :facilityIds")
    List<Facility> findByFacilityIdInQuery(@Param("facilityIds") Set<Long> facilityIds);
}