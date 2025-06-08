package ru.be.prog.platform.course.service.course.model.entity.progress.survey.question;

import lombok.*;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;

import javax.validation.constraints.NotNull;

@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SingleQuestionDetails implements QuestionDetails {
    private final int questionId;
    private int answer;
    private final String type = "single-question";
}
