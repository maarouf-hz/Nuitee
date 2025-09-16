package com.example.test.controller;

import com.example.test.dto.hotel.HotelDto;
import com.example.test.exception.ApiErrorResponse;
import com.example.test.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hotels")
@AllArgsConstructor
@Tag(name = "Hotels", description = "Cupid Hotels API")
public class HotelController {

    private final HotelService hotelService;

    @Operation(
            summary = "Import/Sync hotel from Cupid",
            description = "Fetch a hotel from Cupid API by ID and language, and save/update it in DB."
    )
    @ApiResponse(responseCode = "200", description = "Hotel synced successfully")
    @PostMapping("/{id}/sync")
    public ResponseEntity<Void> syncHotel(
            @Parameter(description = "Hotel ID", example = "1641879")
            @PathVariable long id,

            @Parameter(description = "Language code (default = en)", example = "en")
            @RequestParam(defaultValue = "en") String lang
    ) {
        HotelDto hotelDto = hotelService.importHotelByIdAndLang(id, lang);

        if (hotelDto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
    }


    @Operation(
            summary = "Get hotel from DB",
            description = "Retrieve a hotel directly from DB by ID and language. Returns 404 if not found."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Hotel found"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Hotel not found in DB",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected error",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<HotelDto> getHotelFromDb(
            @Parameter(description = "Hotel ID", example = "1641879")
            @PathVariable long id,

            @Parameter(description = "Language code (default = en)", example = "en")
            @RequestParam(defaultValue = "en") String lang
    ) {
        HotelDto hotelDto = hotelService.getHotelFromDb(id, lang);

        if (hotelDto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(hotelDto);
    }
}
