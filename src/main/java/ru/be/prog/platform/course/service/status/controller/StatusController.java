package ru.be.prog.platform.course.service.status.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.be.prog.platform.course.service.status.module.dto.StatusDto;
import ru.be.prog.platform.course.service.status.module.entity.Status;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import ru.be.prog.platform.course.service.status.service.StatusService;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/status")
@RequiredArgsConstructor
public class StatusController {
    private final StatusService service;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<Status>> getAll() {
        return ResponseEntity.ok(service.findAllStatuses());
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<StatusDto> getById(@PathVariable UUID id) {
        return service.findStatusByUserId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<StatusDto> create(@RequestBody Status status) {
        StatusDto saved = service.createStatus(status);
        return ResponseEntity
                .created(URI.create("/status/" + status.getId()))
                .body(saved);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<StatusDto> update(
            @PathVariable UUID id,
            @RequestBody Status status
    ) {
        if (!service.isExisted(id)) {
            return ResponseEntity.notFound().build();
        }
        status.setId(id);
        return ResponseEntity.ok(service.updateStatus(status));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        if (!service.isExisted(id)) {
            return ResponseEntity.notFound().build();
        }
        service.deleteStatus(id);
        return ResponseEntity.noContent().build();
    }
}
