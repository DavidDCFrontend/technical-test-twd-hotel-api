package com.hotel.technical_test_twd.service;

import com.hotel.technical_test_twd.dtos.AddressRequest;
import com.hotel.technical_test_twd.dtos.CreateHotelRequest;
import com.hotel.technical_test_twd.exception.ResourceNotFoundException;
import com.hotel.technical_test_twd.model.Address;
import com.hotel.technical_test_twd.model.Hotel;
import com.hotel.technical_test_twd.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService implements IHotelService {

    private final HotelRepository hotelRepository;

    @Override
    public Hotel createHotel(CreateHotelRequest request) {
        Hotel hotel = request.toEntity();
        return hotelRepository.save(hotel);
    }

    @Override
    public Page<Hotel> getAllHotels(Pageable pageable) {
        return hotelRepository.findAll(pageable);
    }

    @Override
    public List<Hotel> getHotelsByCity(String city) {
        return hotelRepository.findByAddressCity(city);
    }

    @Override
    public Hotel updateHotelAddress(Long id, AddressRequest newAddress) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel con id " + id + " no encontrado"));

        Address currentAddress = hotel.getAddress();
        currentAddress.setStreet(newAddress.getStreet());
        currentAddress.setCity(newAddress.getCity());
        currentAddress.setCountry(newAddress.getCountry());
        currentAddress.setPostcode(newAddress.getPostcode());

        return hotelRepository.save(hotel);
    }

    @Override
    public void deleteHotel(Long id) {
        if(!hotelRepository.existsById(id)) {
            throw new ResourceNotFoundException("Hotel con id " + id + " no encontrado");
        }
        hotelRepository.deleteById(id);
    }
}
