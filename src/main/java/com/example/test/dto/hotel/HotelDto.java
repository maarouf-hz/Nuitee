package com.example.test.dto.hotel;

import com.example.test.dto.facility.FacilityDto;
import com.example.test.dto.policy.PolicyDto;
import com.example.test.dto.room.RoomDto;
import lombok.Data;

import java.util.Set;

@Data
public class HotelDto {
    private Long hotelId;
    private Long cupidId;
    private String hotelName;
    private String description;
    private String markdownDescription;
    private String importantInfo;
    private String language;
    private String mainImageTh;
    private String hotelType;
    private Integer stars;
    private Double rating;
    private Integer reviewCount;
    private AddressDto address;
    private Set<PhotoDto> photos;
    private Set<PolicyDto> policies;
    private CheckinDto checkin;
    private Set<RoomDto> rooms;
}
