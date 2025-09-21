package demo.bookings.airdemo.flight;

import demo.bookings.airdemo.aircraft.AircraftRepository;
import demo.bookings.airdemo.airport.AirportRepository;
import demo.bookings.airdemo.common.FlightStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightRepository flights;
    private final AirportRepository airports;
    private final AircraftRepository aircrafts;

    public FlightController(FlightRepository flights, AirportRepository airports, AircraftRepository aircrafts) {
        this.flights = flights;
        this.airports = airports;
        this.aircrafts = aircrafts;
    }

    @GetMapping
    public List<FlightDto> all() {
        return flights.findAllWithJoins().stream()
                .map(this::toDto)
                .toList();
    }

    private FlightDto toDto(Flight f) {
        return new FlightDto(
                f.getId(),
                f.getFlightNo(),
                f.getDepartureAirport().getCode(),
                f.getArrivalAirport().getCode(),
                f.getAircraft().getCode(),
                f.getStatus().name(),
                f.getScheduledDeparture(),
                f.getScheduledArrival(),
                f.getActualDeparture(),
                f.getActualArrival()
        );
    }


    @PostMapping
    public ResponseEntity<Flight> create(@RequestParam String flightNo,
                                         @RequestParam String dep,   // airport_code
                                         @RequestParam String arr,   // airport_code
                                         @RequestParam String ac,    // aircraft_code
                                         @RequestParam String depAt, // ISO-8601
                                         @RequestParam String arrAt) {
        var f = new Flight();
        f.setFlightNo(flightNo);
        f.setDepartureAirport(airports.findById(dep).orElseThrow());
        f.setArrivalAirport(airports.findById(arr).orElseThrow());
        f.setAircraft(aircrafts.findById(ac).orElseThrow());
        f.setScheduledDeparture(OffsetDateTime.parse(depAt));
        f.setScheduledArrival(OffsetDateTime.parse(arrAt));
        f.setStatus(FlightStatus.Scheduled);
        return ResponseEntity.ok(flights.save(f));
    }
}
