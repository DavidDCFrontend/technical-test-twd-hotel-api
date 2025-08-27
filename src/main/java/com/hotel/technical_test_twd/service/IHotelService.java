package com.hotel.technical_test_twd.service;

import com.hotel.technical_test_twd.dtos.AddressRequest;
import com.hotel.technical_test_twd.dtos.CreateHotelRequest;
import com.hotel.technical_test_twd.model.Hotel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IHotelService {

    Hotel createHotel(CreateHotelRequest createHotelRequest);
    Page<Hotel> getAllHotels(Pageable pageable);
    List<Hotel> getHotelsByCity(String city);
    Hotel updateHotelAddress(Long id, AddressRequest newAddress);
    void deleteHotel(Long id);
}
