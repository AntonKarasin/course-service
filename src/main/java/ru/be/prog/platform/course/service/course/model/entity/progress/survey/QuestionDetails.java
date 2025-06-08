package ru.be.prog.platform.course.service.course.model.entity.progress.survey;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.MultiQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.SingleQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.TextQuestionDetails;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = SingleQuestionDetails.class, name = "single-question"),
        @JsonSubTypes.Type(value = MultiQuestionDetails.class, name = "multi-question"),
        @JsonSubTypes.Type(value = TextQuestionDetails.class, name = "text-question")
})
public interface QuestionDetails {
    int getQuestionId();
}
