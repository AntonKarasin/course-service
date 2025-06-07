package ru.be.prog.platform.course.service.course.model.entity.progress;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.SurveyProgressDetails;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(LessonProgress.LESSON_PROGRESS_TABLE)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class LessonProgress {

    @Id
    @Column(LESSON_PROGRESS_ID)
    private UUID id;

    @Column(LESSON_PROGRESS_USER_ID)
    private String userId;

    @Column(LESSON_PROGRESS_MODULE_ID)
    private UUID moduleId;

    @Column(LESSON_PROGRESS_LESSON_ID)
    private UUID lessonId;

    @Column(LESSON_PROGRESS_COMPLETED_AT)
    private LocalDateTime completedAt;
    
    @Column(LESSON_PROGRESS_DETAILS)
    @Transient
    private LessonProgressDetails details;

    public LessonProgress(String userId, UUID moduleId, UUID lessonId, LessonProgressDetails details) {
        this.userId = userId;
        this.moduleId = moduleId;
        this.lessonId = lessonId;
        this.details = details;
        completedAt = LocalDateTime.now();
    }

    public static final String LESSON_PROGRESS_TABLE = "lesson_progress";
    public static final String LESSON_PROGRESS_ID = "id";
    public static final String LESSON_PROGRESS_USER_ID = "user_id";
    public static final String LESSON_PROGRESS_MODULE_ID = "module_id";
    public static final String LESSON_PROGRESS_LESSON_ID = "lesson_id";
    public static final String LESSON_PROGRESS_COMPLETED_AT = "completed_at";
    public static final String LESSON_PROGRESS_DETAILS = "details";
}
