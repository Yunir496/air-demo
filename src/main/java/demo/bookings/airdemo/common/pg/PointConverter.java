package demo.bookings.airdemo.common.pg;

import demo.bookings.airdemo.airport.GeoPoint;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.postgresql.util.PGobject;

@Converter(autoApply = false)
public class PointConverter implements AttributeConverter<GeoPoint, PGobject> {

    @Override
    public PGobject convertToDatabaseColumn(GeoPoint attribute) {
        if (attribute == null) return null;
        try {
            PGobject obj = new PGobject();
            obj.setType("point");
            // (x,y) -> (lon,lat)
            obj.setValue("(" + attribute.getLongitude() + "," + attribute.getLatitude() + ")");
            return obj;
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid GeoPoint", e);
        }
    }

    @Override
    public GeoPoint convertToEntityAttribute(PGobject dbData) {
        if (dbData == null || dbData.getValue() == null) return null;
        String v = dbData.getValue().trim();
        if (v.startsWith("(") && v.endsWith(")")) {
            v = v.substring(1, v.length() - 1);
        }
        String[] p = v.split(",");
        if (p.length != 2) {
            throw new IllegalArgumentException("Invalid point: " + dbData.getValue());
        }
        return new GeoPoint(Double.parseDouble(p[0]), Double.parseDouble(p[1]));
    }
}
