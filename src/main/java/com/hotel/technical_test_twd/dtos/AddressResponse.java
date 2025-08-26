package com.hotel.technical_test_twd.dtos;

import com.hotel.technical_test_twd.model.Address;

public class AddressResponse {
    private String street;
    private String city;
    private String country;
    private String postcode;

    public AddressResponse(Address address) {
        this.street = address.getStreet();
        this.city = address.getCity();
        this.country = address.getCountry();
        this.postcode = address.getPostcode();
    }

    public String getStreet() {return street;}
    public String getCity() {return city;}
    public String getCountry() {return country;}
    public String getPostcode() {return postcode;}
}
