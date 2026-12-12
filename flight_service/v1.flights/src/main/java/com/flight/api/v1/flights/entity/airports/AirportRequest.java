package com.flight.api.v1.flights.entity.airports;



public record AirportRequest(

           String iataCode,
           String name,
           String city,
           String country,
           String countryCode,
           String timezone,
           Boolean active
) {

    public boolean isActiveOrDefault() {
        return active == null || active;
    }

}
