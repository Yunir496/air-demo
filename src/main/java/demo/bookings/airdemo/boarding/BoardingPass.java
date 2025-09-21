package demo.bookings.airdemo.boarding;

import com.fasterxml.jackson.annotation.JsonIgnore;
import demo.bookings.airdemo.ticketflight.TicketFlight;
import demo.bookings.airdemo.ticketflight.TicketFlightId;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "boarding_passes", schema = "bookings",
        uniqueConstraints = {
                @UniqueConstraint(name="uk_flight_boarding_no", columnNames={"flight_id","boarding_no"}),
                @UniqueConstraint(name="uk_flight_seat_no",    columnNames={"flight_id","seat_no"})
        })
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class BoardingPass {


    @EmbeddedId
    private TicketFlightId id;


    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumns({
            @JoinColumn(name="ticket_no", referencedColumnName="ticket_no", nullable=false),
            @JoinColumn(name="flight_id", referencedColumnName="flight_id", nullable=false)
    })
    @JsonIgnore
    private TicketFlight ticketFlight;

    @Column(name = "boarding_no", nullable = false)
    private Integer boardingNo;

    @Column(name = "seat_no", length = 4, nullable = false)
    private String seatNo;
}
