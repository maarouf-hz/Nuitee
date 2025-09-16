package com.example.test.dto.cupid;

import com.example.test.dto.hotel.AddressDto;
import com.example.test.dto.hotel.CheckinDto;
import com.example.test.dto.hotel.PhotoDto;
import com.example.test.dto.room.RoomDto;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class CupidHotelResponse {
    @JsonProperty("hotel_id")
    private Long hotelId;
    @JsonProperty("cupid_id")
    private Long cupidId;
    @JsonProperty("main_image_th")
    private String mainImageTh;
    @JsonProperty("hotel_type")
    private String hotelType;
    @JsonProperty("hotel_type_id")
    private Long hotelTypeId;
    private String chain;
    @JsonProperty("chain_id")
    private Long chainId;
    private Double latitude;
    private Double longitude;
    @JsonProperty("hotel_name")
    private String hotelName;
    private String phone;
    private String fax;
    private String email;
    private AddressDto address;
    private Integer stars;
    @JsonProperty("airport_code")
    private String airportCode;
    private Double rating;
    @JsonProperty("review_count")
    private Integer reviewCount;
    private String description;
    @JsonProperty("markdown_description")
    private String markdownDescription;
    @JsonProperty("important_info")
    private String importantInfo;

    @JsonProperty("photos")
    private List<PhotoDto> photos;
    @JsonProperty("policies")
    private List<CupidPolicyResponse> policies;
    @JsonProperty("checkin")
    private CheckinDto checkin;
    @JsonProperty("rooms")
    private List<RoomDto> rooms;
    @JsonProperty("facilities")
    private List<CupidHotelFacilityResponse> facilities;
}
