package demo.bookings.airdemo.ticketflight;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ticket_flights", schema = "bookings")
public class TicketFlight {

    @EmbeddedId
    private TicketFlightId id;

    @Column(name = "fare_conditions", nullable = false, length = 10)
    private String fareConditions;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    public TicketFlight() {}

    public TicketFlight(TicketFlightId id, String fareConditions, BigDecimal amount) {
        this.id = id;
        this.fareConditions = fareConditions;
        this.amount = amount;
    }

    public TicketFlightId getId() { return id; }
    public void setId(TicketFlightId id) { this.id = id; }

    public String getFareConditions() { return fareConditions; }
    public void setFareConditions(String fareConditions) { this.fareConditions = fareConditions; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
