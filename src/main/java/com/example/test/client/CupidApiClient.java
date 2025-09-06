package com.example.test.client;

import com.example.test.dto.cupid.CupidHotelResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class CupidApiClient {

    private final WebClient webClient;

    public CupidApiClient(@Value("${cupid.api.base-url}") String baseUrl,
                          @Value("${cupid.api.key}") String apiKey) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("x-api-key", apiKey) // adapt if Cupid uses another header
                .build();
    }

    public Mono<CupidHotelResponse> fetchHotelById(Long id, String lang) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/property/{id}/lang/{lang}")
                        .build(id, lang))
                .retrieve()
                .bodyToMono(CupidHotelResponse.class);
    }


}
