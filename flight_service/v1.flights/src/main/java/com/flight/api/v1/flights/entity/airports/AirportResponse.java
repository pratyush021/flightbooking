package com.flight.api.v1.flights.entity.airports;


import java.time.Instant;

public record AirportResponse(
        Long id,
        String iataCode,
        String name,
        String city,
        String country,
        String countryCode,
        String timezone,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {
    public static AirportResponse from(Airport airport) {
        return new AirportResponse(
                airport.getId(),
                airport.getIataCode(),
                airport.getName(),
                airport.getCity(),
                airport.getCountry(),
                airport.getCountryCode(),
                airport.getTimezone(),
                airport.getActive(),
                airport.getCreatedAt(),
                airport.getUpdatedAt()
        );
    }
}