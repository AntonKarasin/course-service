package ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey;

import lombok.*;
import org.springframework.data.relational.core.mapping.Table;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Lesson;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.LessonContent;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SurveyLessonContent implements LessonContent {
    private final String type;
    private final List<Question> questions;
    public SurveyLessonContent() {
        type = "SURVEY";
        questions = new ArrayList<Question>();
    }
}
