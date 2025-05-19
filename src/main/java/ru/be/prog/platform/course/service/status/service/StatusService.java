package ru.be.prog.platform.course.service.status.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.be.prog.platform.course.service.status.module.dto.StatusDto;
import ru.be.prog.platform.course.service.status.module.entity.Status;
import ru.be.prog.platform.course.service.status.repository.StatusRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StatusService {

    private final StatusRepository repository;

    public List<Status> findAllStatuses(){
        return (List<Status>) repository.findAll();
    }

    public Optional<StatusDto> findStatusByUserId(UUID id){
        Status status = repository.findById(id).orElseThrow(() -> new RuntimeException("Status not found"));
        return Optional.ofNullable(statusToDto(status));
    }

    public StatusDto statusToDto(Status status){
        return new StatusDto(
                status.getId(),
                status.getDate(),
                status.getText(),
                status.getUserId(),
                status.getModuleId()
        );
    }
    public StatusDto createStatus(Status status){
        Status saved = repository.save(status);
        return statusToDto(saved);
    }

    public StatusDto updateStatus(Status status){
        Status updated = repository.save(status);
        return statusToDto(updated);
    }

    public void deleteStatus(UUID id){
        repository.deleteById(id);
    }

    public Boolean isExisted(UUID id){
        return repository.existsById(id);
    }
}
