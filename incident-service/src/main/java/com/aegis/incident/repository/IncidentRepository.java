package com.aegis.incident.repository;

import com.aegis.incident.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

    List<Incident> findByStatusIgnoreCase(String status);

    List<Incident> findBySeverityIgnoreCase(String severity);
}
