package com.flight.api.v1.flights.controller;

import com.flight.api.v1.flights.entity.airports.Airport;
import com.flight.api.v1.flights.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class FlightController {

    @Autowired
    private FlightService flightService;


    @GetMapping("/api/v1/airports")
    public ResponseEntity<List<Airport>> getAllAirports(
            @RequestParam String query,
            @RequestParam(defaultValue = "10") int limit
    ) {
        return ResponseEntity.ok(flightService.getAllAirports(query, limit));
    }

}
