package com.example.test.mapper;

import com.example.test.dto.room.BedTypeDto;
import com.example.test.entity.BedType;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BedTypeMapper {
    BedTypeDto toDto(BedType entity);
    BedType toEntity(BedTypeDto dto);
}
