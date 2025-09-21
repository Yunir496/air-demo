package demo.bookings.airdemo.ticketflight;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/ticket-flights")
public class TicketFlightController {

    private final TicketFlightRepository repo;

    public TicketFlightController(TicketFlightRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<TicketFlight> all() {
        return repo.findAll();
    }

    @GetMapping(params = {"ticketNo", "flightId"})
    public ResponseEntity<TicketFlight> one(@RequestParam String ticketNo,
                                            @RequestParam Long flightId) {
        var id = new TicketFlightId(ticketNo, flightId);
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Transactional
    public ResponseEntity<TicketFlight> create(@RequestParam String ticketNo,
                                               @RequestParam Long flightId,
                                               @RequestParam String fare,
                                               @RequestParam BigDecimal amount) {
        var id = new TicketFlightId(ticketNo, flightId);


        var existing = repo.findById(id);
        if (existing.isPresent()) {
            return ResponseEntity.ok(existing.get());
        }

        var tf = new TicketFlight();
        tf.setId(id);
        tf.setFareConditions(fare);
        tf.setAmount(amount);

        try {
            var saved = repo.save(tf);
            return ResponseEntity.ok(saved);
        } catch (DataIntegrityViolationException ex) {

            return repo.findById(id)
                    .map(ResponseEntity::ok)
                    .orElseThrow(() -> new IllegalStateException(
                            "Duplicate insert race, but row not found after retry", ex));
        }
    }
}
