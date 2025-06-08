package ru.be.prog.platform.course.service.course.web;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgressDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.MultiQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.SingleQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.TextQuestionDetails;
import ru.be.prog.platform.course.service.course.service.CourseProgressService;
import ru.be.prog.platform.course.service.generated.api.ProgressApi;
import ru.be.prog.platform.course.service.generated.model.MultiQuestionAnswerDto;
import ru.be.prog.platform.course.service.generated.model.QuestionAnswerDto;
import ru.be.prog.platform.course.service.generated.model.SingleQuestionAnswerDto;
import ru.be.prog.platform.course.service.generated.model.TextQuestionAnswerDto;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class CourseProgressController implements ProgressApi {
    private final CourseProgressService courseProgressService;

    public ResponseEntity<Void> lessonQuestionAnswer(String userId, UUID lessonId, QuestionAnswerDto questionAnswerDto) {
        QuestionDetails questionDetails;
        switch (questionAnswerDto.getType().getValue()) {
            case ("single-question"): {
                SingleQuestionAnswerDto singleQuestionAnswerDto = (SingleQuestionAnswerDto) questionAnswerDto;
                questionDetails = new SingleQuestionDetails(singleQuestionAnswerDto.getQuestionId(), singleQuestionAnswerDto.getAnswer());
                break;
            }
            case ("multi-question"): {
                MultiQuestionAnswerDto multiQuestionAnswerDto = (MultiQuestionAnswerDto) questionAnswerDto;
                questionDetails = new MultiQuestionDetails(multiQuestionAnswerDto.getQuestionId(), multiQuestionAnswerDto.getAnswer());
                break;
            }
            case ("text-question"): {
                TextQuestionAnswerDto textQuestionAnswerDto = (TextQuestionAnswerDto) questionAnswerDto;
                questionDetails = new TextQuestionDetails(textQuestionAnswerDto.getQuestionId(), textQuestionAnswerDto.getAnswer());
                break;
            }
            default: {
                throw new IllegalArgumentException("questionAnswerDto type must be from list [ single-question, multi-question, text-question ]");
            }
        }
        courseProgressService.postQuestionAnswer(userId, lessonId, questionDetails);
        return ResponseEntity.ok(null);
    }
}
