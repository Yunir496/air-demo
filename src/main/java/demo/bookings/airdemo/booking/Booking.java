package demo.bookings.airdemo.booking;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "bookings", schema = "bookings")
@Data @NoArgsConstructor @AllArgsConstructor
public class Booking {
    @Id
    @Column(name = "book_ref", length = 6, nullable = false, columnDefinition = "char(6)")
    private String ref;

    @Column(name = "book_date", nullable = false)
    private OffsetDateTime bookDate;

    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;
}
