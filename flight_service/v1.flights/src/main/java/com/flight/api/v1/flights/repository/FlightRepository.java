package com.flight.api.v1.flights.repository;

import com.flight.api.v1.flights.entity.airports.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Airport, Long> {
}
