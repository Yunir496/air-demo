package demo.bookings.airdemo.booking;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingRepository repo;
    public BookingController(BookingRepository repo){ this.repo = repo; }

    @GetMapping public List<Booking> all(){ return repo.findAll(); }

    @PostMapping
    public ResponseEntity<Booking> create(@RequestParam String ref,
                                          @RequestParam String dateIso,
                                          @RequestParam BigDecimal total){
        var b = new Booking(ref, OffsetDateTime.parse(dateIso), total);
        return ResponseEntity.ok(repo.save(b));
    }
}
