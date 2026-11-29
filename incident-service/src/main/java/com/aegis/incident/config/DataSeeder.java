package com.aegis.incident.config;

import com.aegis.incident.entity.Incident;
import com.aegis.incident.repository.IncidentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedIncidentData(IncidentRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            Incident s0 = new Incident();
            s0.setTitle("Building fire at Market Street");
            s0.setDescription("Heavy smoke from 3rd floor of a commercial complex");
            s0.setType("FIRE");
            s0.setSeverity("HIGH");
            s0.setStatus("REPORTED");
            s0.setLocation("Market Street, City Center");
            s0.setLatitude(17.385);
            s0.setLongitude(78.4867);
            s0.setReportedBy("admin1");
            repository.save(s0);

            Incident s1 = new Incident();
            s1.setTitle("Road accident on Highway 65");
            s1.setDescription("Two-vehicle collision, 3 injured");
            s1.setType("ACCIDENT");
            s1.setSeverity("CRITICAL");
            s1.setStatus("DISPATCHED");
            s1.setLocation("Highway 65, KM 12");
            s1.setLatitude(17.4126);
            s1.setLongitude(78.4482);
            s1.setReportedBy("dispatcher1");
            repository.save(s1);

            System.out.println("[AEGIS] Sample incident data inserted");
        };
    }
}
