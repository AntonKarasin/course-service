package ru.be.prog.platform.course.service.course.model.entity.progress.survey.question;

import lombok.*;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;

@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TextQuestionDetails implements QuestionDetails {
    private final int questionId;
    private String answer;
    private final String type = "text-question";
}
