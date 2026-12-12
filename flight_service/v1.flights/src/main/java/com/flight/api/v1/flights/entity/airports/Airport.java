package com.flight.api.v1.flights.entity.airports;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.Instant;
import java.util.Locale;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Data
@ToString
@Table(
        name = "airports",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_airports_iata_code", columnNames = "iata_code")
        },
        indexes = {
                @Index(name = "idx_airports_city", columnList = "city"),
                @Index(name = "idx_airports_name", columnList = "name")
        }
)
public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "iata_code", nullable = false, length = 3)
    private String iataCode;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "city", nullable = false, length = 100)
    private String city;

    @Column(name = "country", nullable = false, length = 100)
    private String country;

    @Column(name = "country_code", nullable = false, length = 2, columnDefinition = "CHAR(2)")
    private String countryCode;

    @Column(name = "timezone", nullable = false, length = 64)
    private String timezone;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "DATETIME(3)")
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false, columnDefinition = "DATETIME(3)")
    private Instant updatedAt;

    @Column(name = "active", nullable = false)
    private Boolean active = Boolean.TRUE;

    @PrePersist
    @PreUpdate
    private void normalizeAndValidate() {
        if (this.iataCode != null) {
            this.iataCode = this.iataCode.trim().toUpperCase(Locale.ROOT);
        }
        if (this.countryCode != null) {
            this.countryCode = this.countryCode.trim().toUpperCase(Locale.ROOT);
        }
        if (this.name != null) {
            this.name = this.name.trim();
        }
        if (this.city != null) {
            this.city = this.city.trim();
        }
        if (this.country != null) {
            this.country = this.country.trim();
        }

    }

}
