package ru.be.prog.platform.course.service.status.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ru.be.prog.platform.course.service.common.AbstractIntegrationTest;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.MultiQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.SingleQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.TextQuestionDetails;
import ru.be.prog.platform.course.service.course.service.CourseProgressService;
import ru.be.prog.platform.course.service.course.web.CourseProgressController;
import ru.be.prog.platform.course.service.generated.model.*;

import java.util.List;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CourseProgressController.class)
public class CourseProgressControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CourseProgressService courseProgressService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testLessonQuestionAnswer() throws Exception {
        UUID lessonId = UUID.randomUUID();
        QuestionAnswerDto questionAnswerDto1 = new SingleQuestionAnswerDto(1, 0, QuestionType.SINGLE_QUESTION);
        QuestionAnswerDto questionAnswerDto2 = new MultiQuestionAnswerDto(List.of(0, 1), 1, QuestionType.MULTI_QUESTION);
        QuestionAnswerDto questionAnswerDto3 = new TextQuestionAnswerDto("answer 1", 2, QuestionType.TEXT_QUESTION);
        mockMvc.perform(post("/progress/lesson/question")
                .param("user_id", "admin")
                .param("lesson_id", lessonId.toString())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(questionAnswerDto1))
        ).andExpect(status().isOk());

        mockMvc.perform(post("/progress/lesson/question")
                .param("user_id", "admin")
                .param("lesson_id", lessonId.toString())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(questionAnswerDto2))
        ).andExpect(status().isOk());

        mockMvc.perform(post("/progress/lesson/question")
                .param("user_id", "admin")
                .param("lesson_id", lessonId.toString())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(questionAnswerDto3))
        ).andExpect(status().isOk());
    }
}
