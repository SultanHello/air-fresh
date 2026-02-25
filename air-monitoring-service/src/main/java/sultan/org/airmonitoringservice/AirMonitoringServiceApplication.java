package sultan.org.airmonitoringservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


@SpringBootApplication
@EnableDiscoveryClient
public class AirMonitoringServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AirMonitoringServiceApplication.class, args);
    }

}
