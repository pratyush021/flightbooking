package com.flight.api.v1.flights.service;

import com.flight.api.v1.flights.entity.airports.Airport;
import com.flight.api.v1.flights.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {


    @Autowired
    private FlightRepository flightRepository;

    public List<Airport> getAllAirports() {
        return flightRepository.findAll();
    }
}
