package demo.bookings.airdemo.boarding;

import demo.bookings.airdemo.ticketflight.TicketFlightId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardingPassRepository extends JpaRepository<BoardingPass, TicketFlightId> {
}
