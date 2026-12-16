package com.flight.api.v1.flights.service;

import com.flight.api.v1.flights.entity.airports.Airport;
import com.flight.api.v1.flights.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FlightService {


    @Autowired
    private FlightRepository flightRepository;

    public List<Airport> getAllAirports(String query, int limit) {
        String term = query.strip();
        if (term.length() < 2 || term.length() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "query must be 2–100 characters");
        }
        if (limit < 1 || limit > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "limit must be 1–20");
        }
        return flightRepository.searchAirports(term, PageRequest.of(0, limit));
    }
}
