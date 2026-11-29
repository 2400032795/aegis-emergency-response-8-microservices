package com.aegis.notification.controller;

import com.aegis.notification.entity.Notification;
import com.aegis.notification.repository.NotificationRepository;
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
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationRepository repository;

    public NotificationController(NotificationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Notification> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Notification getById(@PathVariable("id") Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Notification not found with id " + id));
    }

    @PostMapping
    public ResponseEntity<Notification> create(@RequestBody Notification body) {
        body.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(body));
    }

    /** Partial-friendly update: fields you leave out keep their old values. */
    @PutMapping("/{id}")
    public Notification update(@PathVariable("id") Long id, @RequestBody Notification body) {
        Notification existing = getById(id);
        body.setId(id);
        if (body.getRecipient() == null) {
            body.setRecipient(existing.getRecipient());
        }
        if (body.getType() == null) {
            body.setType(existing.getType());
        }
        if (body.getMessage() == null) {
            body.setMessage(existing.getMessage());
        }
        if (body.getPriority() == null) {
            body.setPriority(existing.getPriority());
        }
        if (body.getStatus() == null) {
            body.setStatus(existing.getStatus());
        }
        if (body.getRead() == null) {
            body.setRead(existing.getRead());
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
        result.put("message", "Notification deleted successfully");
        result.put("id", id);
        return result;
    }

    @GetMapping("/recipient/{recipient}")
    public List<Notification> getByRecipient(@PathVariable("recipient") String recipient) {
        return repository.findByRecipientIgnoreCase(recipient);
    }

    @GetMapping("/unread")
    public List<Notification> getUnread() {
        return repository.findByReadFalse();
    }

    @PatchMapping("/{id}/read")
    public Notification markAsRead(@PathVariable("id") Long id) {
        Notification item = getById(id);
        item.setRead(true);
        item.setStatus("READ");
        return repository.save(item);
    }
}
