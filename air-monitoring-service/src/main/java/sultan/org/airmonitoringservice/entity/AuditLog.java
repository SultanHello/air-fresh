package sultan.org.airmonitoringservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_name", length = 100, nullable = false)
    private String user;  // username из JWT или "SYSTEM" для WAQI fetcher

    @Column(name = "action", length = 50, nullable = false)
    private String action;  // "ADD_MEASUREMENT", "CREATE_ALERT", "LOGIN", etc.

    @Column(name = "entity_info", length = 255)
    private String entity;  // "Measurement id=123", "Alert id=45" и т.д.

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @PrePersist
    protected void onCreate() {
        this.timestamp = LocalDateTime.now();
    }

    // Опционально: IP, дополнительные детали
    // private String ipAddress;
    // private String details;
}