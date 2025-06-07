package ru.be.prog.platform.course.service.course.model.entity.progress.survey.question;

import lombok.*;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;

@RequiredArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TextQuestionDetails implements QuestionDetails {
    private String answer;
    private final int questionId;
    private final String type = "text-question";
}
