package ru.be.prog.platform.course.service.status.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.be.prog.platform.course.service.generated.model.StatusCreateDto;
import ru.be.prog.platform.course.service.generated.model.StatusDto;
import ru.be.prog.platform.course.service.generated.model.StatusUpdateDto;
import ru.be.prog.platform.course.service.status.mapper.StatusMapper;
import ru.be.prog.platform.course.service.status.model.entity.Status;
import ru.be.prog.platform.course.service.status.repository.StatusRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.StreamSupport;


@Service
@RequiredArgsConstructor
public class StatusService {

    private final StatusRepository repository;
    private final StatusMapper statusMapper;

    public List<StatusDto> findAllStatuses() {
        return StreamSupport.stream(repository.findAll().spliterator(), false)
                .map(statusMapper::statusToDto)
                .toList();
    }

    public Optional<StatusDto> findStatusByUserId(UUID id) {
        Status status = repository.findById(id).orElseThrow(() -> new RuntimeException("Status not found"));
        return Optional.ofNullable(statusMapper.statusToDto(status));
    }

    public StatusDto createStatus(StatusCreateDto dto) {
        Status saved = repository.save(statusMapper.entityFromCreateDto(dto));
        return statusMapper.statusToDto(saved);
    }

    public StatusDto updateStatus(UUID id, StatusUpdateDto dto) {
        Status updated = repository.save(statusMapper.entityFromUpdateDto(id, dto));
        return statusMapper.statusToDto(updated);
    }

    public void deleteStatus(UUID id) {
        repository.deleteById(id);
    }

    public Boolean isExisted(UUID id) {
        return repository.existsById(id);
    }
}
