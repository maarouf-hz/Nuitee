package com.example.test.mapper;

import com.example.test.dto.cupid.CupidHotelResponse;
import com.example.test.dto.hotel.HotelDto;
import com.example.test.entity.*;
import com.example.test.service.FacilityService;
import com.example.test.service.HotelService;
import com.example.test.service.impl.HotelServiceImpl;
import org.mapstruct.*;

import java.util.HashSet;
import java.util.Set;


@Mapper(
        componentModel = "spring",
        uses = { PhotoMapper.class, CheckinMapper.class, RoomMapper.class, FacilityMapper.class },
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        collectionMappingStrategy = CollectionMappingStrategy.ACCESSOR_ONLY
)
public interface HotelMapper {

    @Mapping(target = "reviews", ignore = true)
    @Mapping(target = "id", ignore = true)
    Hotel toEntity(CupidHotelResponse dto, @Context String lang);

    @Mapping(target = "reviews", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateHotelFromEntity(Hotel source, @MappingTarget Hotel target);

    HotelDto toDto(Hotel hotel);

    @Mapping(target = "hotelName", source = "hotelName")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "markdownDescription", source = "markdownDescription")
    @Mapping(target = "importantInfo", source = "importantInfo")
    @Mapping(target = "address", source = "address")
    @Mapping(target = "language", source = "language")
    void applyTranslation(@MappingTarget HotelDto dto, HotelTranslation translation);

    @AfterMapping
    default void linkPhotos(@MappingTarget Hotel hotel, @Context FacilityService facilityService, @Context HotelService hotelService) {
        if (hotel.getPhotos() != null) {
            hotel.getPhotos().forEach(photo -> photo.setHotel(hotel));
        }
        if (hotel.getPolicies() != null) {
            hotel.getPolicies().forEach(policy -> policy.setHotel(hotel));
        }
        if (hotel.getCheckin() != null) {
            // normalize checkin
            var checkin = hotel.getCheckin();
            checkin.setHotel(hotel);

            if (checkin.getInstructions() != null) {
                Set<Instruction> updatedInstructions = new HashSet<>();
                for (var instruction : checkin.getInstructions()) {
                    instruction.setCheckin(checkin);
                    updatedInstructions.add(instruction);
                }
                checkin.setInstructions(updatedInstructions);
            }
        }

        if (hotel.getRooms() != null) {
            hotel.getRooms().forEach(room -> {
                room.setHotel(hotel);
            });
        }
    }
    @AfterMapping
    default void linkFacilities(
            @MappingTarget Hotel hotel,
            @Context FacilityService facilityService
    ) {
        if (hotel.getFacilities() != null && !hotel.getFacilities().isEmpty()) {
            Set<Facility> managedFacilities = new HashSet<>();
            for (Facility f : hotel.getFacilities()) {
                Facility managed = facilityService.findOrCreate(
                        f.getFacilityId(),
                        f.getFacility(),
                        f.getSort()
                );
                managedFacilities.add(managed);
            }
            // Replace transient set with managed ones
            hotel.setFacilities(managedFacilities);
        }
    }


}

