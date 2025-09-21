package demo.bookings.airdemo.flight;

import java.time.OffsetDateTime;

public record FlightDto(
        Long id,
        String flightNo,
        String departureAirport,
        String arrivalAirport,
        String aircraftCode,
        String status,
        OffsetDateTime scheduledDeparture,
        OffsetDateTime scheduledArrival,
        OffsetDateTime actualDeparture,
        OffsetDateTime actualArrival
) {}
