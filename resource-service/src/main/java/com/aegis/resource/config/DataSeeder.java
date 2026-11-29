package com.aegis.resource.config;

import com.aegis.resource.entity.EmergencyResource;
import com.aegis.resource.repository.EmergencyResourceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedEmergencyResourceData(EmergencyResourceRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            EmergencyResource s0 = new EmergencyResource();
            s0.setName("Ambulance AMB-101");
            s0.setType("AMBULANCE");
            s0.setStatus("AVAILABLE");
            s0.setLocation("City General Hospital");
            s0.setCapacity(2);
            s0.setContactNumber("108");
            repository.save(s0);

            EmergencyResource s1 = new EmergencyResource();
            s1.setName("Fire Truck FT-201");
            s1.setType("FIRE_TRUCK");
            s1.setStatus("AVAILABLE");
            s1.setLocation("Central Fire Station");
            s1.setCapacity(6);
            s1.setContactNumber("101");
            repository.save(s1);

            EmergencyResource s2 = new EmergencyResource();
            s2.setName("Police Patrol PP-301");
            s2.setType("POLICE_CAR");
            s2.setStatus("DEPLOYED");
            s2.setLocation("North Police Station");
            s2.setCapacity(4);
            s2.setContactNumber("100");
            repository.save(s2);

            System.out.println("[AEGIS] Sample resource data inserted");
        };
    }
}
