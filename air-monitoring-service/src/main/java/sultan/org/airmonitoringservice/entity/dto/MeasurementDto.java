package sultan.org.airmonitoringservice.entity.dto;

import lombok.Data;

@Data
public class MeasurementDto {
    private Long sensorId;
    private double latitude;
    private double longitude;
    private int aqi;
}