package ru.be.prog.platform.course.service.course.model.entity.lesson.content;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.SurveyLessonContent;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = SurveyLessonContent.class, name = "SURVEY")
})
public interface LessonContent {
    String getType();
}
