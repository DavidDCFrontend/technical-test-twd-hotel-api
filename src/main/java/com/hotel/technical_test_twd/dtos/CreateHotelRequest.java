package com.hotel.technical_test_twd.dtos;

import com.hotel.technical_test_twd.model.Hotel;
import com.hotel.technical_test_twd.model.enums.Category;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateHotelRequest {

    @NotBlank(message = "Es obligatorio introducir un nombre para el hotel")
    private String name;

    @NotNull(message = "Es obligatorio introducir una categoría para el hotel")
    @Min(1) @Max(5)
    private Integer stars;

    @Valid
    @NotNull(message = "Es obligatorio introducir una dirección para el hotel")
    private AddressRequest address;

    public CreateHotelRequest() {}

    public CreateHotelRequest(String name, Integer stars, AddressRequest address) {
        this.name = name;
        this.stars = stars;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getStars() {
        return stars;
    }

    public void setStars(Integer stars) {
        this.stars = stars;
    }

    public AddressRequest getAddress() {
        return address;
    }

    public void setAddress(AddressRequest address) {
        this.address = address;
    }

    public Hotel toEntity() {
        return Hotel.builder()
                .name(this.name)
                .category(Category.fromValor(this.stars))
                .address(this.address.toEntity())
                .build();
    }
}
