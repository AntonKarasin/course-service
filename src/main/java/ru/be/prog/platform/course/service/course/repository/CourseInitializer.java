package ru.be.prog.platform.course.service.course.repository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Chapter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Lesson;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Module;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Subchapter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.SurveyLessonContent;
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgress;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.SurveyProgressDetails;

import java.util.UUID;


@Component
@RequiredArgsConstructor
public class CourseInitializer {

    private final ModuleRepository moduleRepository;
    private final ChapterRepository chapterRepository;
    private final SubchapterRepository subchapterRepository;
    private final LessonRepository lessonRepository;

    private final UserProgressRepository userProgressRepository;
    private final CourseProgressRepository courseProgressRepository;

    private final JdbcClient jdbcClient;

    public UUID INITIAL_MODULE_ID;
    public String INITIAL_USER_ID = "admin";

    @PostConstruct
    public void init() {
        userProgressRepository.deleteAll();
        courseProgressRepository.deleteAll();
        lessonRepository.deleteAll();
        subchapterRepository.deleteAll();
        chapterRepository.deleteAll();
        moduleRepository.deleteAll();


        Module module = moduleRepository.save(new Module("Test"));
        INITIAL_MODULE_ID = module.getId();

        int size = 4;

        for (int i = 1; i <= size; i++) {
            Chapter chapter = chapterRepository.save(new Chapter("chapter-" + i, i, module.getId()));
            for (int j = 1; j <= size; j++) {
                Subchapter subchapter = subchapterRepository.save(new Subchapter("subchapter-" + i + "-" + j, j, chapter.getId()));
                for (int k = 1; k <= size; k++) {
                    Lesson lesson = lessonRepository.save(new Lesson("lesson-" + i + "-" + j + "-" + k, k, "lecture", new SurveyLessonContent(), subchapter.getId()));
                    if (k <= size / 2) {
                        courseProgressRepository.save(new LessonProgress(INITIAL_USER_ID, INITIAL_MODULE_ID, lesson.getId(), new SurveyProgressDetails()));
                    }
                }
            }
        }

//        UserProgress userProgress = userProgressRepository.save(new UserProgress(INITIAL_USER_ID, INITIAL_MODULE_ID, null));

    }
}
