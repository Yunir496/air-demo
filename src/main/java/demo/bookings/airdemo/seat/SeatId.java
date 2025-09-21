package demo.bookings.airdemo.seat;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Embeddable
@Data @NoArgsConstructor @AllArgsConstructor
public class SeatId implements Serializable {
    @Column(name = "aircraft_code", length = 3, nullable = false, columnDefinition = "char(3)")
    private String aircraftCode;

    @Column(name = "seat_no", length = 4, nullable = false)
    private String seatNo;
}
