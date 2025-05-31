package ru.be.prog.platform.course.service.course.model.entity.lesson;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.util.List;
import java.util.UUID;

import static ru.be.prog.platform.course.service.course.model.entity.lesson.Subchapter.SUBCHAPTER_CHAPTER_ID;
import static ru.be.prog.platform.course.service.course.model.entity.lesson.Subchapter.SUBCHAPTER_POSITION;

@Table(Chapter.CHAPTER_TABLE)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Chapter {

    @Id
    @Column(CHAPTER_ID)
    private UUID id;

    @Column(CHAPTER_TITLE)
    private String title;

    @Column(CHAPTER_POSITION)
    private Integer position;

    @Column(CHAPTER_MODULE_ID)
    private UUID moduleId;

    @MappedCollection(idColumn = SUBCHAPTER_CHAPTER_ID, keyColumn = SUBCHAPTER_POSITION)
    private List<Subchapter> subchapters;

    public Chapter(String title, Integer position, UUID moduleId) {
        this.title = title;
        this.position = position;
        this.moduleId = moduleId;
    }

    public static final String CHAPTER_TABLE = "chapters";
    public static final String CHAPTER_ID = "id";
    public static final String CHAPTER_TITLE = "title";
    public static final String CHAPTER_POSITION = "position";
    public static final String CHAPTER_MODULE_ID = "module_id";
}
