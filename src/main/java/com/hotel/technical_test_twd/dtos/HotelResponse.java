package com.hotel.technical_test_twd.dtos;

import com.hotel.technical_test_twd.model.Hotel;

public class HotelResponse {

    private Long id;
    private String name;
    private Integer stars;
    private AddressResponse address;

    public HotelResponse(Hotel hotel) {
        this.id = hotel.getId();
        this.name = hotel.getName();
        this.stars = hotel.getCategory().getValue();
        this.address = new AddressResponse(hotel.getAddress());
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getStars() { return stars; }
    public AddressResponse getAddress() { return address; }
}
