package demo.bookings.airdemo.aircraft;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aircrafts")
public class AircraftController {

    private final AircraftRepository repo;

    public AircraftController(AircraftRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Aircraft> all() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<Aircraft> create(@RequestBody Aircraft body) {

        return ResponseEntity.ok(repo.save(body));
    }
}
