package demo.bookings.airdemo.flight;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    @Query("""
         select f from Flight f
         join fetch f.departureAirport
         join fetch f.arrivalAirport
         join fetch f.aircraft
         """)
    List<Flight> findAllWithJoins();
}
