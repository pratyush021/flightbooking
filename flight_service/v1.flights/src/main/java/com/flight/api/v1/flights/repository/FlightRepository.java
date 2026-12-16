package com.flight.api.v1.flights.repository;

import com.flight.api.v1.flights.entity.airports.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Airport, Long> {

    @Query("""
            select a from Airport a
            where a.active = true and (
                locate(lower(:term), lower(a.iataCode)) > 0
                or locate(lower(:term), lower(a.city)) > 0
                or locate(lower(:term), lower(a.name)) > 0
                or locate(lower(:term), lower(a.country)) > 0
                or locate(lower(:term), lower(a.countryCode)) > 0
                or locate(lower(:term), lower(a.timezone)) > 0
            )
            order by case
                when lower(a.iataCode) = lower(:term) then 0
                when locate(lower(:term), lower(a.iataCode)) = 1 then 1
                else 2
            end, a.iataCode
            """)
    List<Airport> searchAirports(@Param("term") String term, Pageable pageable);
}
