package ru.be.prog.platform.course.service.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.be.prog.platform.course.service.course.repository.*;

@IntegrationTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(
        classes = PostgresConfiguration.class
)
public class AbstractIntegrationTest extends AbstractSpringTest {
    @Autowired
    ChapterRepository chapterRepository;
    @Autowired
    CourseProgressRepository courseProgressRepository;
    @Autowired
    LessonRepository lessonRepository;
    @Autowired
    ModuleRepository moduleRepository;
    @Autowired
    SubchapterRepository subchapterRepository;
    @Autowired
    UserProgressRepository userProgressRepository;
    @BeforeEach
    void init() {
        courseProgressRepository.deleteAll();
        userProgressRepository.deleteAll();
        lessonRepository.deleteAll();
        subchapterRepository.deleteAll();
        chapterRepository.deleteAll();
        moduleRepository.deleteAll();
    }
}
