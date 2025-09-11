package com.example.test.mapper;

import com.example.test.dto.hotel.CheckinDto;
import com.example.test.entity.Checkin;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        uses = { InstructionMapper.class },
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface CheckinMapper {
    CheckinDto toDto(Checkin entity);
    Checkin toEntity(CheckinDto dto);
}
