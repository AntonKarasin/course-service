package ru.be.prog.platform.course.service.status.module.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record StatusDto (
    UUID id,
    LocalDateTime date,
    String text,
    UUID userId,
    UUID moduleId

){}
