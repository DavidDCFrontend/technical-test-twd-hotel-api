package com.hotel.technical_test_twd.service;

import com.hotel.technical_test_twd.dtos.AddressRequest;
import com.hotel.technical_test_twd.dtos.CreateHotelRequest;
import com.hotel.technical_test_twd.model.Hotel;

import java.util.List;

public interface IHotelService {

    Hotel createHotel(CreateHotelRequest createHotelRequest);
    List<Hotel> getAllHotels();
    List<Hotel> getHotelsByCity(String city);
    Hotel updateHotelAddress(Long id, AddressRequest newAddress);
    void deleteHotel(Long id);
}
