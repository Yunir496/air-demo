package demo.bookings.airdemo.boarding;

import demo.bookings.airdemo.ticketflight.TicketFlight;
import demo.bookings.airdemo.ticketflight.TicketFlightId;
import demo.bookings.airdemo.ticketflight.TicketFlightRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boarding")
public class BoardingPassController {

    private final BoardingPassRepository repo;
    private final TicketFlightRepository tfs;

    public BoardingPassController(BoardingPassRepository repo, TicketFlightRepository tfs) {
        this.repo = repo;
        this.tfs = tfs;
    }

    @GetMapping
    public List<BoardingPass> all() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<BoardingPass> create(@RequestParam String ticketNo,
                                               @RequestParam Long flightId,
                                               @RequestParam Integer boardingNo,
                                               @RequestParam String seatNo) {
        var id = new TicketFlightId(ticketNo, flightId);

        var existing = repo.findById(id);
        if (existing.isPresent()) return ResponseEntity.ok(existing.get());

        TicketFlight tf = tfs.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("TicketFlight not found: " + id));

        var bp = new BoardingPass();
        bp.setId(id);
        bp.setTicketFlight(tf);
        bp.setBoardingNo(boardingNo);
        bp.setSeatNo(seatNo);

        return ResponseEntity.ok(repo.save(bp));
    }
}
