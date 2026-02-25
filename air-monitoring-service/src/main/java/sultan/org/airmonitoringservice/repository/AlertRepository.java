package sultan.org.airmonitoringservice.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sultan.org.airmonitoringservice.entity.Alert;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {

    // Пример: последние N алертов
    List<Alert> findTop10ByOrderByTimestampDesc();

    // Пример: алерты за последние сутки по уровню
    @Query("SELECT a FROM Alert a " +
           "WHERE a.timestamp >= :since " +
           "AND a.level >= :minLevel " +
           "ORDER BY a.timestamp DESC")
    List<Alert> findRecentHighLevelAlerts(
            @Param("since") LocalDateTime since,
            @Param("minLevel") int minLevel
    );

    // По конкретному региону (H3 индекс)
    List<Alert> findByRegionOrderByTimestampDesc(String region);

    // Количество алертов за период
    long countByTimestampBetween(LocalDateTime start, LocalDateTime end);
}