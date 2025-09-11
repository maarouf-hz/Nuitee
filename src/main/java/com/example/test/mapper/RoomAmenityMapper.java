package com.example.test.mapper;

import com.example.test.dto.room.RoomAmenityDto;
import com.example.test.entity.RoomAmenity;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoomAmenityMapper {
    RoomAmenityDto toDto(RoomAmenity entity);
    RoomAmenity toEntity(RoomAmenityDto dto);
}
