package ru.be.prog.platform.course.service.course.model.entity.lesson;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.util.List;
import java.util.UUID;


import static ru.be.prog.platform.course.service.course.model.entity.lesson.Chapter.CHAPTER_MODULE_ID;
import static ru.be.prog.platform.course.service.course.model.entity.lesson.Chapter.CHAPTER_POSITION;

@Table(Module.MODULE_TABLE)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Module {

    @Id
    @Column(MODULE_ID)
    private UUID id;

    @Column(MODULE_TITLE)
    private String title;

    @MappedCollection(idColumn = CHAPTER_MODULE_ID, keyColumn = CHAPTER_POSITION)
    private List<Chapter> chapters;

    public Module(String title) {
        this.title = title;
    }

    public static final String MODULE_TABLE = "modules";
    public static final String MODULE_ID = "id";
    public static final String MODULE_TITLE = "title";
}
