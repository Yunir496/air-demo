
package demo.bookings.airdemo.airport;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/airports")
public class AirportController {
    private final AirportRepository repo;
    public AirportController(AirportRepository repo) { this.repo = repo; }

    @PostMapping
    public ResponseEntity<Airport> create(
            @RequestBody AirportDto dto) {
        var airport = Airport.builder()
                .code(dto.code())
                .name(dto.name())
                .city(dto.city())
                .coordinates(new GeoPoint(dto.longitude().doubleValue(), dto.latitude().doubleValue()))
                .timezone(dto.timezone())
                .build();
        return ResponseEntity.ok(repo.save(airport));
    }

    public record AirportDto(
            String code,
            String name,
            String city,
            BigDecimal longitude,
            BigDecimal latitude,
            String timezone
    ) {}
}
