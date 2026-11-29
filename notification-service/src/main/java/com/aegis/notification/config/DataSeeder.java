package com.aegis.notification.config;

import com.aegis.notification.entity.Notification;
import com.aegis.notification.repository.NotificationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedNotificationData(NotificationRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            Notification s0 = new Notification();
            s0.setRecipient("DISPATCH_CENTER");
            s0.setType("INCIDENT_ALERT");
            s0.setMessage("New HIGH severity fire reported at Market Street");
            s0.setPriority("HIGH");
            repository.save(s0);

            Notification s1 = new Notification();
            s1.setRecipient("responder1");
            s1.setType("ASSIGNMENT");
            s1.setMessage("You are assigned to incident #2 (Highway 65)");
            s1.setPriority("URGENT");
            repository.save(s1);

            System.out.println("[AEGIS] Sample notification data inserted");
        };
    }
}
