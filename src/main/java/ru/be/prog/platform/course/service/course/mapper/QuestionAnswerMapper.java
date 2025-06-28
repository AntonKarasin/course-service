package ru.be.prog.platform.course.service.course.mapper;

import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.MultiQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.SingleQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.TextQuestionDetails;
import ru.be.prog.platform.course.service.generated.model.MultiQuestionAnswerDto;
import ru.be.prog.platform.course.service.generated.model.QuestionAnswerDto;
import ru.be.prog.platform.course.service.generated.model.SingleQuestionAnswerDto;
import ru.be.prog.platform.course.service.generated.model.TextQuestionAnswerDto;

public class QuestionAnswerMapper {
    public static QuestionDetails toQuestionDetails(QuestionAnswerDto dto) {
        return switch (dto.getType().getValue()) {
            case "single-question" -> {
                var single = (SingleQuestionAnswerDto) dto;
                yield new SingleQuestionDetails(single.getQuestionId(), single.getAnswer());
            }
            case "multi-question" -> {
                var multi = (MultiQuestionAnswerDto) dto;
                yield new MultiQuestionDetails(multi.getQuestionId(), multi.getAnswer());
            }
            case "text-question" -> {
                var text = (TextQuestionAnswerDto) dto;
                yield new TextQuestionDetails(text.getQuestionId(), text.getAnswer());
            }
            default -> throw new IllegalArgumentException(
                    "Unsupported question type: " + dto.getType().getValue()
            );
        };
    }
}
