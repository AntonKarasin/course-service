package ru.be.prog.platform.course.service.course.model.entity.progress;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.SurveyProgressDetails;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = SurveyProgressDetails.class, name = "SURVEY")
})
public interface LessonProgressDetails {
    String getType();
}
