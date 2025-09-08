package com.example.test.mapper;

import com.example.test.dto.cupid.CupidHotelResponse;
import com.example.test.dto.hotel.HotelDto;
import com.example.test.entity.Hotel;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        uses = { PhotoMapper.class },
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        collectionMappingStrategy = CollectionMappingStrategy.ACCESSOR_ONLY
)
public interface HotelMapper {

    @Mapping(target = "reviews", ignore = true)
    @Mapping(target = "id", ignore = true)
    Hotel toEntity(CupidHotelResponse dto, @Context String lang);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(CupidHotelResponse dto, @MappingTarget Hotel entity, @Context String lang);

    @Mapping(target = "reviews", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateHotelFromEntity(Hotel source, @MappingTarget Hotel target);

    HotelDto toDto(Hotel hotel);

    @AfterMapping
    default void linkPhotos(@MappingTarget Hotel hotel) {
        if (hotel.getPhotos() != null) {
            hotel.getPhotos().forEach(photo -> photo.setHotel(hotel));
        }
        if (hotel.getPolicies() != null) {
            hotel.getPolicies().forEach(policy -> policy.setHotel(hotel));
        }
    }
}

