package com.hotel.technical_test_twd.dtos;

import com.hotel.technical_test_twd.model.Address;
import jakarta.validation.constraints.NotBlank;

public class AddressRequest {

    @NotBlank(message = "La calle es obligatoria")
    private String street;

    @NotBlank(message = "La ciudad es obligatoria")
    private String city;

    @NotBlank(message = "El país es obligatorio")
    private String country;

    @NotBlank(message = "El código postal es obligatorio")
    private String postcode;

    public AddressRequest() {}

    public AddressRequest(String street, String city, String country, String postcode) {
        this.street = street;
        this.city = city;
        this.country = country;
        this.postcode = postcode;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public Address toEntity() {
        return Address.builder()
                .street(this.street)
                .city(this.city)
                .country(this.country)
                .postcode(this.postcode)
                .build();
    }
}
