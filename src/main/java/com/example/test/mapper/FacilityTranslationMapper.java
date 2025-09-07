package com.example.test.mapper;

import com.example.test.dto.cupid.CupidFacilityResponse;
import com.example.test.entity.FacilityTranslation;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FacilityTranslationMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "facility", ignore = true) // prevent recursion
    @Mapping(target = "language", expression = "java(lang)") // ✅ use expression
    @Mapping(target = "name", source = "dto.facility")
    FacilityTranslation toEntity(CupidFacilityResponse dto, @Context String lang);

    @Mapping(target = "facility", ignore = true)
    @Mapping(target = "language", expression = "java(lang)") // ✅ use expression
    @Mapping(target = "name", source = "dto.facility")
    void updateTranslationFromDto(CupidFacilityResponse dto,
                                  @MappingTarget FacilityTranslation translation,
                                  @Context String lang);
}

