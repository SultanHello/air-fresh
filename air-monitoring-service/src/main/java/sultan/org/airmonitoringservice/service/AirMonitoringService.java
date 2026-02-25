package sultan.org.airmonitoringservice.service;

import com.uber.h3core.H3Core;
import org.springframework.stereotype.Service;
import sultan.org.airmonitoringservice.entity.Alert;
import sultan.org.airmonitoringservice.entity.AuditLog;
import sultan.org.airmonitoringservice.entity.Measurement;
import sultan.org.airmonitoringservice.entity.dto.MeasurementDto;
import sultan.org.airmonitoringservice.repository.AlertRepository;
import sultan.org.airmonitoringservice.repository.AuditLogRepository;
import sultan.org.airmonitoringservice.repository.MeasurementRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AirMonitoringService {

    private final MeasurementRepository measurementRepo;
    private final AlertRepository alertRepo;
    private final AuditLogRepository auditRepo;
    private final H3Core h3Core;

    public AirMonitoringService(MeasurementRepository mr, AlertRepository ar, AuditLogRepository audr) throws Exception {
        this.measurementRepo = mr;
        this.alertRepo = ar;
        this.auditRepo = audr;
        this.h3Core = H3Core.newInstance();
    }

    public Measurement addMeasurement(MeasurementDto dto, String username, List<String> roles) {
        if (!roles.contains("TECHNICIAN") && !roles.contains("SYSTEM")) {
            throw new RuntimeException("Access denied: only TECHNICIAN or SYSTEM");
        }

        // H3 v4.x
        long h3Long = h3Core.latLngToCell(dto.getLatitude(), dto.getLongitude(), 8);
        String h3Index = h3Core.h3ToString(h3Long);  // hex-строка для хранения/поиска

        Measurement measurement = Measurement.builder()
                .sensorId(dto.getSensorId())
                .latitude(dto.getLatitude())
                .longitude(dto.getLongitude())
                .aqi(dto.getAqi())
                .h3Index(h3Index)
                .build();

        Measurement saved = measurementRepo.save(measurement);

        // Alert если AQI > 150
        if (dto.getAqi() > 150) {
            Alert alert = new Alert();
            alert.setRegion(h3Index);  // храним строку
            alert.setLevel(dto.getAqi() > 250 ? 3 : (dto.getAqi() > 200 ? 2 : 1));
            alert.setTimestamp(LocalDateTime.now());
            alertRepo.save(alert);
        }

        // Audit
        AuditLog log = new AuditLog();
        log.setUser(username);
        log.setAction("ADD_MEASUREMENT");
        log.setEntity("Measurement id=" + saved.getId());
        log.setTimestamp(LocalDateTime.now());
        auditRepo.save(log);

        return saved;
    }

    public double getAvgAqi(String h3Index) {
        return measurementRepo.avgByH3(h3Index).orElse(0.0);
    }
    public List<Alert> getAlertsByRegion(String h3Index) {
        return alertRepo.findByRegionOrderByTimestampDesc(h3Index);
    }

    public List<Alert> getAlerts() {
        return alertRepo.findAll();
    }
    public List<AuditLog> getAuditByUser(String username) {
        return auditRepo.findByUserOrderByTimestampDesc(username);
    }

    public List<AuditLog> getAuditLogs() {
        return auditRepo.findAll();
    }
}