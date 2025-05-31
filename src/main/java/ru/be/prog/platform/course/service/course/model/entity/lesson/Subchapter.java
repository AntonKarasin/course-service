package ru.be.prog.platform.course.service.course.model.entity.lesson;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.util.List;
import java.util.UUID;

import static ru.be.prog.platform.course.service.course.model.entity.lesson.Lesson.LESSON_POSITION;
import static ru.be.prog.platform.course.service.course.model.entity.lesson.Lesson.LESSON_SUBCHAPTER_ID;

@Table(name = Subchapter.SUBCHAPTER_TABLE)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Subchapter {

    @Id
    @Column(SUBCHAPTER_ID)
    private UUID id;

    @Column(SUBCHAPTER_TITLE)
    private String title;

    @Column(SUBCHAPTER_POSITION)
    private Integer position;

    @Column(SUBCHAPTER_CHAPTER_ID)
    private UUID chapterId;

    @MappedCollection(idColumn = LESSON_SUBCHAPTER_ID, keyColumn = LESSON_POSITION)
    private List<Lesson> lessons;

    public Subchapter(String title, Integer position, UUID chapterId) {
        this.title = title;
        this.position = position;
        this.chapterId = chapterId;
    }

    public static final String SUBCHAPTER_TABLE = "subchapters";
    public static final String SUBCHAPTER_ID = "id";
    public static final String SUBCHAPTER_TITLE = "title";
    public static final String SUBCHAPTER_POSITION = "position";
    public static final String SUBCHAPTER_CHAPTER_ID = "chapter_id";
}
