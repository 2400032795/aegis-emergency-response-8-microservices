package com.aegis.location.config;

import com.aegis.location.entity.Location;
import com.aegis.location.repository.LocationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedLocationData(LocationRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            Location s0 = new Location();
            s0.setName("Market Street Fire Site");
            s0.setAddress("Market Street, City Center");
            s0.setLatitude(17.385);
            s0.setLongitude(78.4867);
            s0.setEntityType("INCIDENT");
            s0.setEntityId(1L);
            repository.save(s0);

            Location s1 = new Location();
            s1.setName("Ambulance AMB-101 live position");
            s1.setAddress("Near City General Hospital");
            s1.setLatitude(17.399);
            s1.setLongitude(78.47);
            s1.setEntityType("RESOURCE");
            s1.setEntityId(1L);
            repository.save(s1);

            System.out.println("[AEGIS] Sample location data inserted");
        };
    }
}
