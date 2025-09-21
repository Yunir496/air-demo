
package demo.bookings.airdemo.airport;

import demo.bookings.airdemo.common.pg.PointConverter;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "airports", schema = "bookings")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Airport {

    @Id
    @Column(name = "airport_code", columnDefinition = "char(3)")
    private String code;

    @Column(name = "airport_name", nullable = false)
    private String name;

    @Column(nullable = false)
    private String city;

    @Convert(converter = PointConverter.class)
    @Column(name = "coordinates", columnDefinition = "point", nullable = false)
    private GeoPoint coordinates;

    @Column(nullable = false)
    private String timezone;
}
