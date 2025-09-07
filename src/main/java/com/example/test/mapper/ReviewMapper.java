package com.example.test.mapper;

import com.example.test.dto.review.ReviewDto;
import com.example.test.entity.Review;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ReviewMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hotel", ignore = true)
    Review toEntity(ReviewDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hotel", ignore = true)
    void updateFromDto(ReviewDto dto, @MappingTarget Review entity);

    ReviewDto toDto(Review entity);
}
