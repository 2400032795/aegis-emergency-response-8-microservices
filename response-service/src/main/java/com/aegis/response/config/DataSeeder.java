package com.aegis.response.config;

import com.aegis.response.entity.EmergencyResponse;
import com.aegis.response.repository.EmergencyResponseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedEmergencyResponseData(EmergencyResponseRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            EmergencyResponse s0 = new EmergencyResponse();
            s0.setIncidentId(2L);
            s0.setResourceId(1L);
            s0.setResponderName("responder1");
            s0.setStatus("EN_ROUTE");
            s0.setNotes("Ambulance dispatched to Highway 65");
            s0.setEtaMinutes(8);
            repository.save(s0);

            System.out.println("[AEGIS] Sample response data inserted");
        };
    }
}
