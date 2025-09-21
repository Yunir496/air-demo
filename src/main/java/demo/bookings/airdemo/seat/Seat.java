package demo.bookings.airdemo.seat;

import com.fasterxml.jackson.annotation.JsonIgnore;
import demo.bookings.airdemo.aircraft.Aircraft;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "seats", schema = "bookings")
@Data @NoArgsConstructor @AllArgsConstructor
public class Seat {

    @EmbeddedId
    private SeatId id;

    @ManyToOne(fetch = FetchType.LAZY) @MapsId("aircraftCode")
    @JoinColumn(name = "aircraft_code", nullable = false)
    @JsonIgnore
    private Aircraft aircraft;

    @Column(name = "fare_conditions", length = 10, nullable = false)
    private String fareConditions; // Economy | Comfort | Business
}
