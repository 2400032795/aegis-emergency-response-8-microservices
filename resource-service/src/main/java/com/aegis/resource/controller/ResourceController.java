package com.aegis.resource.controller;

import com.aegis.resource.entity.EmergencyResource;
import com.aegis.resource.repository.EmergencyResourceRepository;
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
@RequestMapping("/api/resources")
public class ResourceController {

    private final EmergencyResourceRepository repository;

    public ResourceController(EmergencyResourceRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<EmergencyResource> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public EmergencyResource getById(@PathVariable("id") Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found with id " + id));
    }

    @PostMapping
    public ResponseEntity<EmergencyResource> create(@RequestBody EmergencyResource body) {
        body.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(body));
    }

    /** Partial-friendly update: fields you leave out keep their old values. */
    @PutMapping("/{id}")
    public EmergencyResource update(@PathVariable("id") Long id, @RequestBody EmergencyResource body) {
        EmergencyResource existing = getById(id);
        body.setId(id);
        if (body.getName() == null) {
            body.setName(existing.getName());
        }
        if (body.getType() == null) {
            body.setType(existing.getType());
        }
        if (body.getStatus() == null) {
            body.setStatus(existing.getStatus());
        }
        if (body.getLocation() == null) {
            body.setLocation(existing.getLocation());
        }
        if (body.getCapacity() == null) {
            body.setCapacity(existing.getCapacity());
        }
        if (body.getContactNumber() == null) {
            body.setContactNumber(existing.getContactNumber());
        }
        if (body.getCreatedAt() == null) {
            body.setCreatedAt(existing.getCreatedAt());
        }
        return repository.save(body);
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable("id") Long id) {
        getById(id);
        repository.deleteById(id);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("message", "Resource deleted successfully");
        result.put("id", id);
        return result;
    }

    @PatchMapping("/{id}/status")
    public EmergencyResource updateStatus(@PathVariable("id") Long id, @RequestParam("status") String status) {
        EmergencyResource item = getById(id);
        item.setStatus(status.toUpperCase());
        return repository.save(item);
    }

    @GetMapping("/available")
    public List<EmergencyResource> getAvailable() {
        return repository.findByStatusIgnoreCase("AVAILABLE");
    }

    @GetMapping("/type/{type}")
    public List<EmergencyResource> getByType(@PathVariable("type") String type) {
        return repository.findByTypeIgnoreCase(type);
    }
}
