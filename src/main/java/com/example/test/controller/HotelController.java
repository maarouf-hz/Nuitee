package com.example.test.controller;

import com.example.test.dto.hotel.HotelDto;
import com.example.test.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@AllArgsConstructor
@RestController
@RequestMapping("/api/hotels")
@Tag(name = "Hotels", description = "Cupid Hotels API")
public class HotelController {

    private final HotelService hotelService;

    @GetMapping("/{id}")
    public Mono<ResponseEntity<HotelDto>> getHotel(
            @Parameter(description = "Hotel ID", example = "1641879")
            @PathVariable long id,

            @Parameter(description = "Language code (default = en)", example = "en")
            @RequestParam(defaultValue = "en") String lang
    ) {
        return hotelService.importHotelByIdAndLang(id, lang)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

}
