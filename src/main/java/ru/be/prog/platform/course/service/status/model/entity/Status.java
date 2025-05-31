package ru.be.prog.platform.course.service.status.model.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(Status.STATUS_TABLE)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder
public class Status {

    @Id
    @Column(STATUS_ID)
    private UUID id;

    @Column(STATUS_DATE)
    private LocalDateTime date;

    @Column(STATUS_TEXT)
    private String text;

    @Column(STATUS_USERID)
    private UUID userId;

    @Column(STATUS_MODULEID)
    private UUID moduleId;

    public static final String STATUS_TABLE = "statuses";
    public static final String STATUS_ID = "id";
    public static final String STATUS_DATE = "date";
    public static final String STATUS_TEXT = "text";
    public static final String STATUS_USERID = "user_id";
    public static final String STATUS_MODULEID = "module_id";
}
