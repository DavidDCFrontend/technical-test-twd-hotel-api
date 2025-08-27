package com.hotel.technical_test_twd.controller;

import com.hotel.technical_test_twd.dtos.AddressRequest;
import com.hotel.technical_test_twd.dtos.CreateHotelRequest;
import com.hotel.technical_test_twd.dtos.HotelResponse;
import com.hotel.technical_test_twd.model.Hotel;
import com.hotel.technical_test_twd.service.HotelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @PostMapping
    public ResponseEntity<HotelResponse> createHotel(@Valid @RequestBody CreateHotelRequest request) {
        Hotel hotel = hotelService.createHotel(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new HotelResponse(hotel));
    }

    @GetMapping
    public ResponseEntity<Page<HotelResponse>> getAllHotels(Pageable pageable) {
        Page<Hotel> hotels = hotelService.getAllHotels(pageable);
        Page<HotelResponse> response = hotels.map(HotelResponse::new);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/city/{city}")
    public ResponseEntity<List<HotelResponse>> getHotelsByCity(@PathVariable String city) {
        List<HotelResponse> hotels = hotelService.getHotelsByCity(city)
                .stream()
                .map(HotelResponse::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(hotels);
    }

    @PutMapping("/{id}/address")
    public ResponseEntity<HotelResponse> updateHotel(@PathVariable Long id,
                                                     @Valid @RequestBody AddressRequest addressRequest) {

        Hotel updatedHotel = hotelService.updateHotelAddress(id, addressRequest);
        return ResponseEntity.ok(new HotelResponse(updatedHotel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
        return ResponseEntity.noContent().build();
    }
}
