package sultan.org.airmonitoringservice.contoller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import sultan.org.airmonitoringservice.entity.Alert;
import sultan.org.airmonitoringservice.entity.AuditLog;
import sultan.org.airmonitoringservice.entity.Measurement;
import sultan.org.airmonitoringservice.entity.dto.MeasurementDto;
import sultan.org.airmonitoringservice.service.AirMonitoringService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AirMonitoringController {

    private final AirMonitoringService airMonitoringService;

    public AirMonitoringController(AirMonitoringService airMonitoringService) {
        this.airMonitoringService = airMonitoringService;
    }

    @PostMapping("/measurements")
    public Measurement addMeasurement(
            @RequestBody MeasurementDto dto,
            @RequestHeader("X-User-Name") String username,
            @RequestHeader("X-User-Roles") String rolesStr) {

        List<String> roles = List.of(rolesStr.split(","));

        if (!roles.contains("TECHNICIAN") && !roles.contains("SYSTEM")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only TECHNICIAN or SYSTEM can add measurements");
        }

        return airMonitoringService.addMeasurement(dto, username, roles);
    }


    @GetMapping("/analytics/region/{h3Index}")
    public double getAverageAqiByRegion(
            @PathVariable String h3Index,
            @RequestHeader("X-User-Roles") String rolesStr) {

        List<String> roles = List.of(rolesStr.split(","));

        if (!roles.contains("ANALYST") && !roles.contains("ADMIN")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only ANALYST or ADMIN can view analytics");
        }

        return airMonitoringService.getAvgAqi(h3Index);
    }


    @GetMapping("/alerts")
    public List<Alert> getRecentAlerts(
            @RequestHeader("X-User-Roles") String rolesStr) {

        List<String> roles = List.of(rolesStr.split(","));

        if (!roles.contains("ANALYST") && !roles.contains("ADMIN")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only ANALYST or ADMIN can view alerts");
        }

        return airMonitoringService.getAlerts();
    }

    @GetMapping("/alerts/region/{h3Index}")
    public List<Alert> getAlertsByRegion(
            @PathVariable String h3Index,
            @RequestHeader("X-User-Roles") String rolesStr) {

        List<String> roles = List.of(rolesStr.split(","));

        if (!roles.contains("ANALYST") && !roles.contains("ADMIN")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only ANALYST or ADMIN can view regional alerts");
        }

        return airMonitoringService.getAlertsByRegion(h3Index);
    }


    @GetMapping("/audit/recent")
    public List<AuditLog> getRecentAuditLogs(
            @RequestHeader("X-User-Roles") String rolesStr) {

        List<String> roles = List.of(rolesStr.split(","));

        if (!roles.contains("ADMIN")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only ADMIN can view audit logs");
        }

        return airMonitoringService.getAuditLogs();  // например, top 50
    }

    @GetMapping("/audit/user/{username}")
    public List<AuditLog> getAuditByUser(
            @PathVariable String username,
            @RequestHeader("X-User-Roles") String rolesStr) {

        List<String> roles = List.of(rolesStr.split(","));

        if (!roles.contains("ADMIN")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only ADMIN can view user audit");
        }

        return airMonitoringService.getAuditByUser(username);
    }
}