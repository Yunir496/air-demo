package demo.bookings.airdemo.ticketflight;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class TicketFlightId implements Serializable {

    @Column(name = "ticket_no", length = 13, nullable = false)
    private String ticketNo;

    @Column(name = "flight_id", nullable = false)
    private Long flightId;

    public TicketFlightId() {}

    public TicketFlightId(String ticketNo, Long flightId) {
        this.ticketNo = ticketNo;
        this.flightId = flightId;
    }

    public String getTicketNo() { return ticketNo; }
    public void setTicketNo(String ticketNo) { this.ticketNo = ticketNo; }

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TicketFlightId that)) return false;
        return Objects.equals(ticketNo, that.ticketNo)
                && Objects.equals(flightId, that.flightId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticketNo, flightId);
    }
}
