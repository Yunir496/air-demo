package demo.bookings.airdemo.ticketflight;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketFlightRepository extends JpaRepository<TicketFlight, TicketFlightId> {
}
