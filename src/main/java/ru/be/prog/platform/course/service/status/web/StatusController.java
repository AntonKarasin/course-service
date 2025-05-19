package ru.be.prog.platform.course.service.status.web;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.be.prog.platform.course.service.generated.api.StatusApi;
import ru.be.prog.platform.course.service.generated.model.StatusCreateDto;
import ru.be.prog.platform.course.service.generated.model.StatusDto;
import ru.be.prog.platform.course.service.generated.model.StatusUpdateDto;
import org.springframework.http.ResponseEntity;
import ru.be.prog.platform.course.service.status.service.StatusService;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/status")
@RequiredArgsConstructor
public class StatusController implements StatusApi {
    private final StatusService service;

    @Override
    public ResponseEntity<List<StatusDto>> getAllStatuses() {
        return ResponseEntity.ok(service.findAllStatuses());
    }

    @Override
    public ResponseEntity<StatusDto> getStatusById(UUID id) {
        return service.findStatusByUserId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<StatusDto> createStatus(StatusCreateDto statusCreateDto) {
        StatusDto saved = service.createStatus(statusCreateDto);
        return ResponseEntity
                .created(URI.create("/status/" + saved.getId()))
                .body(saved);
    }

    @Override
    public ResponseEntity<StatusDto> updateStatus(UUID id, StatusUpdateDto statusUpdateDto) {
        if (!service.isExisted(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(service.updateStatus(id, statusUpdateDto));
    }

    @Override
    public ResponseEntity<Void> deleteStatus(UUID id) {
        if (!service.isExisted(id)) {
            return ResponseEntity.notFound().build();
        }
        service.deleteStatus(id);
        return ResponseEntity.noContent().build();
    }
}
