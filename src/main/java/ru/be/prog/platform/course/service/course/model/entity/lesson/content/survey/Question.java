package ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.*;
import org.springframework.data.relational.core.mapping.Table;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Chapter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.question.types.MultiQuestion;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.question.types.SingleQuestion;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.question.types.TextQuestion;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = SingleQuestion.class, name = "single-question"),
        @JsonSubTypes.Type(value = MultiQuestion.class, name = "multi-question"),
        @JsonSubTypes.Type(value = TextQuestion.class, name = "text-question"),
})
public interface Question {
    int getId();
    String getType();
}
