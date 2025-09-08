package com.example.test.mapper;

import com.example.test.dto.cupid.CupidPolicyResponse;
import com.example.test.dto.policy.PolicyDto;
import com.example.test.entity.Policy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PolicyMapper {
    Policy toEntity(CupidPolicyResponse dto);
    PolicyDto toDto(Policy entity);
}

