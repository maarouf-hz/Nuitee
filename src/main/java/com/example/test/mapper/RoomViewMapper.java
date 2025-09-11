package com.example.test.mapper;

import com.example.test.dto.room.RoomViewDto;
import com.example.test.entity.RoomView;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoomViewMapper {
    RoomViewDto toDto(RoomView entity);
    RoomView toEntity(RoomViewDto dto);
}
