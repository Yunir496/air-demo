package demo.bookings.airdemo.ticket;

import com.fasterxml.jackson.annotation.JsonIgnore;
import demo.bookings.airdemo.booking.Booking;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

@Entity
@Table(name = "tickets", schema = "bookings")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Ticket {

    @Id
    @Column(name = "ticket_no", length = 13) // char(13) в демо-схеме
    private String ticketNo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_ref", nullable = false)
    @JsonIgnore
    private Booking booking;

    @Column(name = "passenger_id", length = 20)
    private String passengerId;

    @Column(name = "passenger_name", nullable = false)
    private String passengerName;

    @Column(name = "contact_data", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, Object> contactData;
}
