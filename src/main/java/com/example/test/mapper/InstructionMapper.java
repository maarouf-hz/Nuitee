package com.example.test.mapper;

import com.example.test.dto.hotel.InstructionDto;
import com.example.test.entity.Instruction;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface InstructionMapper {
    InstructionDto toDto(Instruction entity);
    Instruction toEntity(InstructionDto dto);
}
