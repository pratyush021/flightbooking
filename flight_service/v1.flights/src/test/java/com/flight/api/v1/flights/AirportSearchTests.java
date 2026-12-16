package com.flight.api.v1.flights;

import com.flight.api.v1.flights.controller.FlightController;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "spring.jpa.hibernate.ddl-auto=none")
@Transactional
class AirportSearchTests {
    private MockMvc mvc;

    @BeforeEach
    void setup(@Autowired FlightController controller, @Autowired JdbcTemplate jdbc) {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
        // MySQL shadows the real table only on this transaction's connection.
        jdbc.execute("CREATE TEMPORARY TABLE airports AS SELECT a.* FROM airports a WHERE 1 = 0");
        for (String code : "AAA AAB AAC AAD AAE AAF AAG AAH AAI AAJ DEB DEL".split(" ")) {
            jdbc.update("""
                    insert into airports (id, iata_code, name, city, country, country_code, timezone,
                                          created_at, updated_at, active)
                    values (?, ?, 'International', ?, 'India', 'IN', 'Asia/Kolkata',
                            current_timestamp, current_timestamp, ?)
                    """, code.hashCode(), code, code.startsWith("A") ? "New Delhi" : "Other", !code.equals("AAA"));
        }
    }

    @AfterEach
    void cleanup(@Autowired JdbcTemplate jdbc) {
        jdbc.execute("DROP TEMPORARY TABLE IF EXISTS airports");
    }

    @Test
    void ranksBeforeLimiting() throws Exception {
        mvc.perform(get("/api/v1/airports").param("query", " dEl ").param("limit", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].iataCode").value("DEL"))
                .andExpect(jsonPath("$[1].iataCode").value("AAB"));

        mvc.perform(get("/api/v1/airports").param("query", "de"))
                .andExpect(jsonPath("$.length()").value(10))
                .andExpect(jsonPath("$[0].iataCode").value("DEB"))
                .andExpect(jsonPath("$[1].iataCode").value("DEL"));
    }

    @Test
    void rejectsInvalidInput() throws Exception {
        mvc.perform(get("/api/v1/airports").param("query", "  "))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/api/v1/airports").param("query", "DEL").param("limit", "21"))
                .andExpect(status().isBadRequest());
    }
}
