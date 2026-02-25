package sultan.org.airmonitoringservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sultan.org.airmonitoringservice.entity.AuditLog;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    // Пример: действия конкретного пользователя
    List<AuditLog> findByUserOrderByTimestampDesc(String user);

    // Пример: все действия за последние N дней
    @Query("SELECT a FROM AuditLog a " +
           "WHERE a.timestamp >= :since " +
           "ORDER BY a.timestamp DESC")
    List<AuditLog> findRecentAuditLogs(@Param("since") LocalDateTime since);

    // По типу действия (ADD_MEASUREMENT, etc.)
    List<AuditLog> findByActionOrderByTimestampDesc(String action);

    // По сущности (Measurement 123, Alert 45, etc.)
    List<AuditLog> findByEntityContainingOrderByTimestampDesc(String entityPart);

    // Количество действий за период
    long countByTimestampBetween(LocalDateTime start, LocalDateTime end);
}