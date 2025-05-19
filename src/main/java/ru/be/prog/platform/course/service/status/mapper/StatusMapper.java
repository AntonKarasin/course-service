package ru.be.prog.platform.course.service.status.mapper;

import org.springframework.stereotype.Component;
import ru.be.prog.platform.course.service.generated.model.StatusCreateDto;
import ru.be.prog.platform.course.service.generated.model.StatusDto;
import ru.be.prog.platform.course.service.generated.model.StatusUpdateDto;
import ru.be.prog.platform.course.service.status.model.entity.Status;

import java.time.OffsetDateTime;
import java.util.UUID;

@Component
public class StatusMapper {

    public StatusDto statusToDto(Status status) {
        return new StatusDto(
                status.getId(),
                OffsetDateTime.from(status.getDate()),
                status.getText(),
                status.getUserId(),
                status.getModuleId()
        );
    }

    public Status entityFromCreateDto(StatusCreateDto dto) {
        return new Status(
                null,
                dto.getDate().toLocalDateTime(),
                dto.getText(),
                dto.getUserId(),
                dto.getModuleId()
        );
    }

    public Status entityFromUpdateDto(UUID id, StatusUpdateDto dto) {
        return new Status(
                id,
                dto.getDate().toLocalDateTime(),
                dto.getText(),
                dto.getUserId(),
                dto.getModuleId()
        );
    }
}
