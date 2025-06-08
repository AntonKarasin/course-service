package ru.be.prog.platform.course.service.course.model.entity.progress.survey.question;

import lombok.*;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MultiQuestionDetails implements QuestionDetails {
    private final int questionId;
    private List<Integer> answers;
    private final String type = "multi-question";
}
