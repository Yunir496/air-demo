package demo.bookings.airdemo.ticket;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import demo.bookings.airdemo.booking.Booking;
import demo.bookings.airdemo.booking.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketRepository ticketRepo;
    private final BookingRepository bookingRepo;
    private final ObjectMapper objectMapper;

    @PostMapping
    public Ticket createTicket(
            @RequestParam String ticketNo,
            @RequestParam String bookRef,
            @RequestParam String pid,
            @RequestParam String pname,
            @RequestParam(required = false) String contactJson
    ) throws Exception {

        Booking booking = bookingRepo.findById(bookRef)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookRef));

        Map<String,Object> contact = null;
        if (contactJson != null && !contactJson.isBlank()) {
            contact = objectMapper.readValue(contactJson, new TypeReference<Map<String,Object>>() {});
        }

        Ticket t = Ticket.builder()
                .ticketNo(ticketNo)
                .booking(booking)
                .passengerId(pid)
                .passengerName(pname)
                .contactData(contact)
                .build();

        return ticketRepo.save(t);
    }
}