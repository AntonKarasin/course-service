package ru.be.prog.platform.course.service.status.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.be.prog.platform.course.service.common.AbstractIntegrationTest;
import ru.be.prog.platform.course.service.course.service.CourseProgressService;
import ru.be.prog.platform.course.service.course.web.CourseProgressController;

@WebMvcTest(CourseProgressController.class)
public class CourseProgressControllerTest extends AbstractIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CourseProgressService courseProgressService;
}
