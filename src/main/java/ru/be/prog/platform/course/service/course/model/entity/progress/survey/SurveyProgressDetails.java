package ru.be.prog.platform.course.service.course.model.entity.progress.survey;

import lombok.*;
import org.springframework.data.annotation.Transient;
import ru.be.prog.platform.course.service.course.model.dto.Progress;
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgressDetails;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SurveyProgressDetails implements LessonProgressDetails {

    private List<QuestionDetails> questionDetails;
    private Progress progress;
    public SurveyProgressDetails() {
        questionDetails = new ArrayList<QuestionDetails>();
        progress = new Progress(1, 0);
    }
    @Transient
    private final String type = "SURVEY";
}
