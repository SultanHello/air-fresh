package sultan.org.airmonitoringservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sultan.org.airmonitoringservice.entity.Measurement;

import java.util.Optional;

public interface MeasurementRepository extends JpaRepository<Measurement, Long> {
    @Query("SELECT AVG(m.aqi) FROM Measurement m WHERE m.h3Index = :h3Index")
    Optional<Double> avgByH3(@Param("h3Index") String h3Index);
}