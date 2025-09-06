package com.example.test.mapper;

import com.example.test.dto.cupid.CupidHotelResponse;
import com.example.test.dto.hotel.HotelDto;
import com.example.test.entity.Hotel;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface HotelMapper {

    // Map from Cupid response to Hotel entity (ignore DB id)
    @Mapping(target = "id", ignore = true)
    Hotel toEntity(CupidHotelResponse dto, @Context String lang);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(CupidHotelResponse dto, @MappingTarget Hotel entity, @Context String lang);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateHotelFromEntity(Hotel source, @MappingTarget Hotel target);

    // Map Hotel entity to DTO
    HotelDto toDto(Hotel hotel);
}
