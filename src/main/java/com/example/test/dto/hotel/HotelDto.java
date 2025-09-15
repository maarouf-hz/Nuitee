package com.example.test.dto.hotel;

import com.example.test.dto.facility.FacilityDto;
import com.example.test.dto.policy.PolicyDto;
import com.example.test.dto.room.RoomDto;
import com.example.test.entity.Facility;
import lombok.Data;

import java.util.List;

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
    private List<PhotoDto> photos;
    private List<PolicyDto> policies;
    private CheckinDto checkin;
    private List<RoomDto> rooms;
    private List<FacilityDto> facilities;
}
