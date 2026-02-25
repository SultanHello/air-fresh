package sultan.org.airmonitoringservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "measurements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder  // если используешь builder-паттерн
@ToString
public class Measurement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sensor_id", nullable = false)
    private Long sensorId;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Column(nullable = false)
    private Integer aqi;  // Air Quality Index

    // Можно добавить другие загрязнители, если нужно
    // private Double pm25;
    // private Double pm10;
    // private Double no2;
    // etc.

    @Column(name = "h3_index", length = 20)
    private String h3Index;  // H3 индекс уровня 8–10 для региона

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
