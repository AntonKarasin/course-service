package ru.be.prog.platform.course.service.course.model.entity.progress.survey.question;

import lombok.*;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;

@RequiredArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SingleQuestionDetails implements QuestionDetails {
    private int answer;
    private final int questionId;
    private final String type = "single-question";
}
