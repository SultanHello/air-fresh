package sultan.org.airmonitoringservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "alerts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "region", length = 20, nullable = false)
    private String region;  // H3 индекс как строка, например "8828308281fffff"

    @Column(name = "level", nullable = false)
    private Integer level;  // 1 = warning, 2 = unhealthy, 3 = hazardous и т.д.

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @PrePersist
    protected void onCreate() {
        this.timestamp = LocalDateTime.now();
    }

    // Опционально: можно добавить описание или причину
    // private String description;
}