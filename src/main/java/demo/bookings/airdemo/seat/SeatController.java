package demo.bookings.airdemo.seat;

import demo.bookings.airdemo.aircraft.AircraftRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
public class SeatController {
    private final SeatRepository seats;
    private final AircraftRepository aircrafts;

    public SeatController(SeatRepository s, AircraftRepository a){ this.seats = s; this.aircrafts = a; }

    @GetMapping public List<Seat> all(){ return seats.findAll(); }

    @PostMapping
    public ResponseEntity<Seat> create(@RequestParam String aircraftCode,
                                       @RequestParam String seatNo,
                                       @RequestParam String fare){
        var ac = aircrafts.findById(aircraftCode).orElseThrow();
        var id = new SeatId(aircraftCode, seatNo);
        var s = new Seat(id, ac, fare);
        return ResponseEntity.ok(seats.save(s));
    }
}
