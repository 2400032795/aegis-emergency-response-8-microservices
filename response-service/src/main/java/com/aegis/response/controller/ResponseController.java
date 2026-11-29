package com.aegis.response.controller;

import com.aegis.response.entity.EmergencyResponse;
import com.aegis.response.repository.EmergencyResponseRepository;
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
@RequestMapping("/api/responses")
public class ResponseController {

    private final EmergencyResponseRepository repository;

    public ResponseController(EmergencyResponseRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<EmergencyResponse> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public EmergencyResponse getById(@PathVariable("id") Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Response not found with id " + id));
    }

    @PostMapping
    public ResponseEntity<EmergencyResponse> create(@RequestBody EmergencyResponse body) {
        body.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(body));
    }

    /** Partial-friendly update: fields you leave out keep their old values. */
    @PutMapping("/{id}")
    public EmergencyResponse update(@PathVariable("id") Long id, @RequestBody EmergencyResponse body) {
        EmergencyResponse existing = getById(id);
        body.setId(id);
        if (body.getIncidentId() == null) {
            body.setIncidentId(existing.getIncidentId());
        }
        if (body.getResourceId() == null) {
            body.setResourceId(existing.getResourceId());
        }
        if (body.getResponderName() == null) {
            body.setResponderName(existing.getResponderName());
        }
        if (body.getStatus() == null) {
            body.setStatus(existing.getStatus());
        }
        if (body.getNotes() == null) {
            body.setNotes(existing.getNotes());
        }
        if (body.getEtaMinutes() == null) {
            body.setEtaMinutes(existing.getEtaMinutes());
        }
        if (body.getDispatchedAt() == null) {
            body.setDispatchedAt(existing.getDispatchedAt());
        }
        if (body.getCompletedAt() == null) {
            body.setCompletedAt(existing.getCompletedAt());
        }
        return repository.save(body);
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable("id") Long id) {
        getById(id);
        repository.deleteById(id);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("message", "Response deleted successfully");
        result.put("id", id);
        return result;
    }

    @PatchMapping("/{id}/status")
    public EmergencyResponse updateStatus(@PathVariable("id") Long id, @RequestParam("status") String status) {
        EmergencyResponse item = getById(id);
        item.setStatus(status.toUpperCase());
        if ("COMPLETED".equals(item.getStatus())) {
            item.setCompletedAt(LocalDateTime.now());
        }
        return repository.save(item);
    }

    @GetMapping("/incident/{incidentId}")
    public List<EmergencyResponse> getByIncident(@PathVariable("incidentId") Long incidentId) {
        return repository.findByIncidentId(incidentId);
    }

    @GetMapping("/status/{status}")
    public List<EmergencyResponse> getByStatus(@PathVariable("status") String status) {
        return repository.findByStatusIgnoreCase(status);
    }
}
