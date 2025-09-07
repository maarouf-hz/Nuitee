package com.example.test.client;

import com.example.test.dto.cupid.CupidFacilityResponse;
import com.example.test.dto.cupid.CupidHotelResponse;
import com.example.test.dto.review.ReviewDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class CupidApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;
    private final String apiKey;

    public CupidApiClient(RestTemplate restTemplate,
                          @Value("${cupid.api.base-url}") String baseUrl,
                          @Value("${cupid.api.key}") String apiKey) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
    }

    public CupidHotelResponse fetchHotelById(Long id, String lang) {
        String url = String.format("%s/property/%d/lang/%s", baseUrl, id, lang);

        HttpHeaders headers = new HttpHeaders();
        headers.set("x-api-key", apiKey);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<CupidHotelResponse> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                CupidHotelResponse.class
        );

        return response.getBody();
    }

    public List<CupidFacilityResponse> getFacilities() {
        String url = baseUrl + "/property/facilities";

        HttpHeaders headers = new HttpHeaders();
        headers.set("x-api-key", apiKey);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<List<CupidFacilityResponse>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                new ParameterizedTypeReference<List<CupidFacilityResponse>>() {}
        );

        return response.getBody();
    }

    public List<ReviewDto> fetchHotelReviews(Long hotelId, int reviewCount) {
        String url = String.format("%s/property/reviews/%d/%d", baseUrl, hotelId, reviewCount);

        HttpHeaders headers = new HttpHeaders();
        headers.set("x-api-key", apiKey);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<List<ReviewDto>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                new ParameterizedTypeReference<List<ReviewDto>>() {}
        );

        return response.getBody();
    }

}