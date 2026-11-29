package com.aegis.location.controller;

import com.aegis.location.entity.Location;
import com.aegis.location.repository.LocationRepository;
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
@RequestMapping("/api/locations")
public class LocationController {

    private final LocationRepository repository;

    public LocationController(LocationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Location> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Location getById(@PathVariable("id") Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Location not found with id " + id));
    }

    @PostMapping
    public ResponseEntity<Location> create(@RequestBody Location body) {
        body.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(body));
    }

    /** Partial-friendly update: fields you leave out keep their old values. */
    @PutMapping("/{id}")
    public Location update(@PathVariable("id") Long id, @RequestBody Location body) {
        Location existing = getById(id);
        body.setId(id);
        if (body.getName() == null) {
            body.setName(existing.getName());
        }
        if (body.getAddress() == null) {
            body.setAddress(existing.getAddress());
        }
        if (body.getLatitude() == null) {
            body.setLatitude(existing.getLatitude());
        }
        if (body.getLongitude() == null) {
            body.setLongitude(existing.getLongitude());
        }
        if (body.getEntityType() == null) {
            body.setEntityType(existing.getEntityType());
        }
        if (body.getEntityId() == null) {
            body.setEntityId(existing.getEntityId());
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
        result.put("message", "Location deleted successfully");
        result.put("id", id);
        return result;
    }

    @GetMapping("/entity/{entityType}/{entityId}")
    public List<Location> getByEntity(@PathVariable("entityType") String entityType,
                                      @PathVariable("entityId") Long entityId) {
        return repository.findByEntityTypeIgnoreCaseAndEntityId(entityType, entityId);
    }

    /** Example: /api/locations/nearby?lat=17.385&lng=78.4867&radiusKm=10 */
    @GetMapping("/nearby")
    public List<Location> getNearby(@RequestParam("lat") double lat,
                                    @RequestParam("lng") double lng,
                                    @RequestParam(value = "radiusKm", defaultValue = "5") double radiusKm) {
        List<Location> result = new ArrayList<>();
        for (Location location : repository.findAll()) {
            if (location.getLatitude() == null || location.getLongitude() == null) {
                continue;
            }
            if (distanceKm(lat, lng, location.getLatitude(), location.getLongitude()) <= radiusKm) {
                result.add(location);
            }
        }
        return result;
    }

    private static double distanceKm(double lat1, double lon1, double lat2, double lon2) {
        double r = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return r * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }
}
