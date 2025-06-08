package ru.be.prog.platform.course.service.course.model.entity.lesson;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.LessonContent;

import java.util.UUID;

@Table(Lesson.LESSON_TABLE)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Lesson {

    @Id
    @Column(LESSON_ID)
    private UUID id;

    @Column(LESSON_TITLE)
    private String title;

    @Column(LESSON_POSITION)
    private Integer position;

    @Column(LESSON_TYPE)
    private String type;

    @Column(LESSON_CONTENT)
    private LessonContent content;

    @Column(LESSON_SUBCHAPTER_ID)
    private UUID subchapterId;

    public Lesson(String title, Integer position, String type, LessonContent content, UUID subchapterId) {
        this.title = title;
        this.position = position;
        this.type = type;
        this.content = content;
        this.subchapterId = subchapterId;
    }

    public static final String LESSON_TABLE = "lessons";
    public static final String LESSON_ID = "id";
    public static final String LESSON_TITLE = "title";
    public static final String LESSON_POSITION = "position";
    public static final String LESSON_TYPE = "type";
    public static final String LESSON_CONTENT = "content";
    public static final String LESSON_SUBCHAPTER_ID = "subchapter_id";

}
