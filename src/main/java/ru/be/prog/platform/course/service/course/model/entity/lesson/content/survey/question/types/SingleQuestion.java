package ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.question.types;

import lombok.*;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.question.content.Option;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.Question;

import java.util.List;

@RequiredArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SingleQuestion implements Question {
    private final int id;
    private final List<Option> options;
    private final String type = "single-question";
}
