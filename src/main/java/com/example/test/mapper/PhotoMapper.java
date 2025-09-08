package com.example.test.mapper;

import com.example.test.dto.hotel.PhotoDto;
import com.example.test.entity.Photo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PhotoMapper {
    Photo toEntity(PhotoDto dto);
    PhotoDto toDto(Photo entity);
}
