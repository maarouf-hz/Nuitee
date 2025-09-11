package com.example.test.mapper;

import com.example.test.dto.room.RoomDto;
import com.example.test.entity.Room;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        uses = { BedTypeMapper.class, RoomAmenityMapper.class, PhotoMapper.class, RoomViewMapper.class },
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface RoomMapper {

    RoomDto toDto(Room entity);

    Room toEntity(RoomDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(RoomDto dto, @MappingTarget Room entity);

    @AfterMapping
    default void linkRoomRelations(@MappingTarget Room room) {
        if (room.getBedTypes() != null) {
            room.getBedTypes().forEach(b -> b.setRoom(room));
        }
        if (room.getRoomAmenities() != null) {
            room.getRoomAmenities().forEach(a -> a.setRoom(room));
        }
        if (room.getPhotos() != null) {
            room.getPhotos().forEach(p -> p.setRoom(room));
        }
        if (room.getViews() != null) {
            room.getViews().forEach(v -> v.setRoom(room));
        }
    }
}
