package ru.be.prog.platform.course.service.course.model.entity.progress.survey.question;

import lombok.*;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;

import java.util.List;

@RequiredArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MultiQuestionDetails implements QuestionDetails {
    private List<Integer> answers;
    private final int questionId;
    private final String type = "multi-question";
}
