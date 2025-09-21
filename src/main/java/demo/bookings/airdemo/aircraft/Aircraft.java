package demo.bookings.airdemo.aircraft;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "aircrafts", schema = "bookings")
@Data @NoArgsConstructor @AllArgsConstructor

public class Aircraft {

    @Id
    @Column(name = "aircraft_code", length = 3, nullable = false, columnDefinition = "char(3)")
    private String code;

    @Column(name = "model", nullable = false)
    private String model;

    @Column(name = "range", nullable = false)
    private Integer range;
}
