package ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey;

import lombok.*;
import org.springframework.data.relational.core.mapping.Table;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Lesson;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.LessonContent;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Getter
@ToString
@EqualsAndHashCode
public class SurveyLessonContent implements LessonContent {
    private final String type;
    private final List<Question> questions;
    public SurveyLessonContent() {
        type = "SURVEY";
        questions = new ArrayList<Question>();
    }
    public SurveyLessonContent(List<Question> questions) {
        type = "SURVEY";
        this.questions = questions;
    }
    public void addQuestion(Question question) {
        questions.add(question);
}
    public Set<Integer> getQuestionIds() {
        return questions.stream().map(Question::getId).collect(Collectors.toSet());
    }
}
