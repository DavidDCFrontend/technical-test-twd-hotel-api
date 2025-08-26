package com.hotel.technical_test_twd.repository;

import com.hotel.technical_test_twd.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
