package com.hotel.technical_test_twd;

import com.hotel.technical_test_twd.model.Address;
import com.hotel.technical_test_twd.model.Hotel;
import com.hotel.technical_test_twd.model.enums.Category;
import com.hotel.technical_test_twd.repository.AddressRepository;
import com.hotel.technical_test_twd.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class TechnicalTestTwdApplication implements CommandLineRunner {

	@Autowired
	public HotelRepository hotelRepository;

	public static void main(String[] args) {
		SpringApplication.run(TechnicalTestTwdApplication.class, args);
	}

	@Override
	public void run(String... args) {
		// Crear hoteles de prueba
		Hotel hotel1 = Hotel.builder()
				.name("Hotel Ritz Madrid")
				.category(Category.FIVE_STAR)
				.address(Address.builder()
						.street("Plaza de la Lealtad 5")
						.city("Madrid")
						.country("España")
						.postcode("28014")
						.build())
				.build();

		Hotel hotel2 = Hotel.builder()
				.name("Hotel Arts Barcelona")
				.category(Category.FIVE_STAR)
				.address(Address.builder()
						.street("Carrer de la Marina 19-21")
						.city("Barcelona")
						.country("España")
						.postcode("08005")
						.build())
				.build();

		Hotel hotel3 = Hotel.builder()
				.name("Hotel Montjuic")
				.category(Category.FOUR_STAR)
				.address(Address.builder()
						.street("Llobregat 27")
						.city("Barcelona")
						.country("España")
						.postcode("08005")
						.build())
				.build();

		hotelRepository.saveAll(List.of(hotel1, hotel2, hotel3));
	}
}
