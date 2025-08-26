package com.hotel.technical_test_twd.repository;

import com.hotel.technical_test_twd.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByAddressCity(String city);
}
