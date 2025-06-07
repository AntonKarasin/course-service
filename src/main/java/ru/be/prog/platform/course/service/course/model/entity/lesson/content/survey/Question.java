package ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.*;
import org.springframework.data.relational.core.mapping.Table;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Chapter;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Question.class, name = "single-question"),
        @JsonSubTypes.Type(value = Question.class, name = "multi-question"),
        @JsonSubTypes.Type(value = Question.class, name = "text-question"),
})
public interface Question {
}
