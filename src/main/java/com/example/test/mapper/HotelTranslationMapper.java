package com.example.test.mapper;

import com.example.test.dto.cupid.CupidHotelResponse;
import com.example.test.dto.hotel.HotelDto;
import com.example.test.entity.HotelTranslation;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface HotelTranslationMapper {

    @Mapping(target = "id", ignore = true)
    HotelTranslation toEntity(CupidHotelResponse response, @Context String lang);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateTranslationFromResponse(CupidHotelResponse response,
                                       @MappingTarget HotelTranslation translation,
                                       @Context String lang);

    HotelDto toDto(HotelTranslation translation);
}
