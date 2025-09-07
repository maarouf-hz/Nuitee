package com.example.test.mapper;

import com.example.test.dto.cupid.CupidFacilityResponse;
import com.example.test.dto.facility.FacilityDto;
import com.example.test.entity.Facility;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FacilityMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "translations", ignore = true)
    Facility toEntity(CupidFacilityResponse dto);

    FacilityDto toDto(Facility entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "translations", ignore = true)
    void updateFacilityFromEntity(Facility source, @MappingTarget Facility target);
}
