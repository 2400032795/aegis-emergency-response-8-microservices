package com.aegis.incident.controller;

import com.aegis.incident.entity.Incident;
import com.aegis.incident.repository.IncidentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentRepository repository;

    public IncidentController(IncidentRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Incident> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Incident getById(@PathVariable("id") Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Incident not found with id " + id));
    }

    @PostMapping
    public ResponseEntity<Incident> create(@RequestBody Incident body) {
        body.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(body));
    }

    /** Partial-friendly update: fields you leave out keep their old values. */
    @PutMapping("/{id}")
    public Incident update(@PathVariable("id") Long id, @RequestBody Incident body) {
        Incident existing = getById(id);
        body.setId(id);
        if (body.getTitle() == null) {
            body.setTitle(existing.getTitle());
        }
        if (body.getDescription() == null) {
            body.setDescription(existing.getDescription());
        }
        if (body.getType() == null) {
            body.setType(existing.getType());
        }
        if (body.getSeverity() == null) {
            body.setSeverity(existing.getSeverity());
        }
        if (body.getStatus() == null) {
            body.setStatus(existing.getStatus());
        }
        if (body.getLocation() == null) {
            body.setLocation(existing.getLocation());
        }
        if (body.getLatitude() == null) {
            body.setLatitude(existing.getLatitude());
        }
        if (body.getLongitude() == null) {
            body.setLongitude(existing.getLongitude());
        }
        if (body.getReportedBy() == null) {
            body.setReportedBy(existing.getReportedBy());
        }
        if (body.getReportedAt() == null) {
            body.setReportedAt(existing.getReportedAt());
        }
        if (body.getUpdatedAt() == null) {
            body.setUpdatedAt(existing.getUpdatedAt());
        }
        return repository.save(body);
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable("id") Long id) {
        getById(id);
        repository.deleteById(id);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("message", "Incident deleted successfully");
        result.put("id", id);
        return result;
    }

    @PatchMapping("/{id}/status")
    public Incident updateStatus(@PathVariable("id") Long id, @RequestParam("status") String status) {
        Incident item = getById(id);
        item.setStatus(status.toUpperCase());
        return repository.save(item);
    }

    @GetMapping("/status/{status}")
    public List<Incident> getByStatus(@PathVariable("status") String status) {
        return repository.findByStatusIgnoreCase(status);
    }

    @GetMapping("/severity/{severity}")
    public List<Incident> getBySeverity(@PathVariable("severity") String severity) {
        return repository.findBySeverityIgnoreCase(severity);
    }
}
