package ru.be.prog.platform.course.service.course.model.entity.progress;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table(UserProgress.USER_PROGRESS_TABLE)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UserProgress {

    @Id
    @Column(USER_PROGRESS_ID)
    private UUID id;

    @Column(USER_PROGRESS_USER_ID)
    private String userId;

    @Column(USER_PROGRESS_MODULE_ID)
    private UUID moduleId;

    @Column(USER_PROGRESS_CURRENT_LESSON_ID)
    private UUID currentLessonId;

    public UserProgress(String userId, UUID moduleId, UUID currentLessonId) {
        this.userId = userId;
        this.moduleId = moduleId;
        this.currentLessonId = currentLessonId;
    }

    public static final String USER_PROGRESS_TABLE = "user_progress";
    public static final String USER_PROGRESS_ID = "id";
    public static final String USER_PROGRESS_USER_ID = "user_id";
    public static final String USER_PROGRESS_MODULE_ID = "module_id";
    public static final String USER_PROGRESS_CURRENT_LESSON_ID = "current_lesson_id";
}
