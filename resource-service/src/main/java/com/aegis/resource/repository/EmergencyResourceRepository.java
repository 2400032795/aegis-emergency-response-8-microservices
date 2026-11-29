package com.aegis.resource.repository;

import com.aegis.resource.entity.EmergencyResource;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmergencyResourceRepository extends JpaRepository<EmergencyResource, Long> {

    List<EmergencyResource> findByStatusIgnoreCase(String status);

    List<EmergencyResource> findByTypeIgnoreCase(String type);
}
