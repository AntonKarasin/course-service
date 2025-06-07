package ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.question.types;
import lombok.*;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.Question;

@RequiredArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TextQuestion implements Question {
    private final int id;
    private final String hint;
    private final String type = "text-question";
}
