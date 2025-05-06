package ru.be.prog.platform.course.service.status.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.be.prog.platform.course.service.status.module.entity.Status;
import ru.be.prog.platform.course.service.status.repository.StatusRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/status")
public class StatusController {
    private final StatusRepository repository;

    public StatusController(StatusRepository repository) {
        this.repository = repository;
    }
    // GET /status
    @GetMapping
    public ResponseEntity<List<Status>> getAll() {
        return ResponseEntity.ok((List<Status>) repository.findAll());
    }

    // GET /status/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Status> getById(@PathVariable UUID id) {
        return repository.findByUserId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /status
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Status> create(@RequestBody Status status) {
        Status saved = repository.save(status);
        return ResponseEntity
                .created(URI.create("/status/" + saved.getId()))
                .body(saved);
    }

    // PUT /status/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Status> update(
            @PathVariable UUID id,
            @RequestBody Status status
    ) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        status.setId(id); // Убедимся, что ID совпадает
        return ResponseEntity.ok(repository.save(status));
    }

    // DELETE /status/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
