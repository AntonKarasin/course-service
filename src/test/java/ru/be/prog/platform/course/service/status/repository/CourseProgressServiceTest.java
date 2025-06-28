package ru.be.prog.platform.course.service.status.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import ru.be.prog.platform.course.service.common.AbstractIntegrationTest;
import ru.be.prog.platform.course.service.course.model.dto.Progress;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Chapter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Lesson;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Module;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Subchapter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.LessonContent;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.Question;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.SurveyLessonContent;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.question.content.Option;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.question.types.MultiQuestion;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.question.types.SingleQuestion;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.question.types.TextQuestion;
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgress;
import ru.be.prog.platform.course.service.course.model.entity.progress.UserProgress;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.SurveyProgressDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.MultiQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.SingleQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.TextQuestionDetails;
import ru.be.prog.platform.course.service.course.repository.CourseProgressRepository;
import ru.be.prog.platform.course.service.course.repository.LessonRepository;
import ru.be.prog.platform.course.service.course.repository.UserProgressRepository;
import ru.be.prog.platform.course.service.course.service.CourseProgressService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public final class CourseProgressServiceTest {
    @Mock
    private CourseProgressRepository courseProgressRepository;

    @Mock
    private UserProgressRepository userProgressRepository;

    @Mock
    private LessonRepository lessonRepository;

    @InjectMocks
    private CourseProgressService courseProgressService;

    @Test
    void shouldGetUserProgress() {
        Lesson lesson = new Lesson(UUID.randomUUID(), "lesson 1", 0, "SURVEY", new SurveyLessonContent(), UUID.randomUUID());
        Module module = new Module(UUID.randomUUID(), "Module 1", List.of());
        UserProgress userProgress = new UserProgress(UUID.randomUUID(), "admin", module.getId(), lesson.getId());
        when(userProgressRepository.findByUserIdAndModuleId(userProgress.getUserId(), userProgress.getModuleId())).thenReturn(Optional.of(userProgress));
        UserProgress recievedUserProgress = courseProgressService.getUserProgress(userProgress.getUserId(), userProgress.getModuleId());
        assertThat(recievedUserProgress).isEqualTo(userProgress);
        when(lessonRepository.findFirstModuleLesson(userProgress.getModuleId())).thenReturn(lesson);
        UserProgress newUserProgress = new UserProgress(UUID.randomUUID(), "new user", module.getId(), lesson.getId());
        when(userProgressRepository.save(any())).thenReturn(newUserProgress);
        recievedUserProgress = courseProgressService.getUserProgress("new user", userProgress.getModuleId());
        assertThat(recievedUserProgress).isEqualTo(newUserProgress);
    }

    @Test
    void shouldGetLessonProgress() {
        Lesson lesson = new Lesson(UUID.randomUUID(), "lesson 1", 0, "SURVEY", new SurveyLessonContent(), UUID.randomUUID());
        LessonProgress lessonProgress = new LessonProgress(UUID.randomUUID(), "admin", lesson.getId(), null, new SurveyProgressDetails());
        when(courseProgressRepository.findByUserIdAndLessonId("admin", lesson.getId())).thenReturn(Optional.of(lessonProgress));
        LessonProgress recievedLessonProgress = courseProgressService.getLessonProgress("admin", lesson.getId()).orElse(null);
        assertThat(recievedLessonProgress).isEqualTo(lessonProgress);
        recievedLessonProgress = courseProgressService.getLessonProgress("new user", lesson.getId()).orElse(null);
        assertThat(recievedLessonProgress).isEqualTo(null);
    }

    @Test
    void shouldGetSubchapterProgress() {
        Subchapter subchapter = new Subchapter(UUID.randomUUID(), "subchapter 1", 0, UUID.randomUUID(), List.of());
        Progress progress = new Progress(10, 5);
        when(courseProgressRepository.findSubchapterProgress("admin", subchapter.getId())).thenReturn(progress);
        Progress recievedProgress = courseProgressService.getSubchapterProgress("admin", subchapter.getId());
        assertThat(recievedProgress).isEqualTo(progress);
        recievedProgress = courseProgressService.getSubchapterProgress("new user", subchapter.getId());
        assertThat(recievedProgress).isEqualTo(null);
    }

    @Test
    void shouldGetChapterProgress() {
        Chapter chapter = new Chapter(UUID.randomUUID(), "chapter 1", 0, UUID.randomUUID(), List.of());
        Progress progress = new Progress(10, 5);
        when(courseProgressRepository.findChapterProgress("admin", chapter.getId())).thenReturn(progress);
        Progress recievedProgress = courseProgressService.getChapterProgress("admin", chapter.getId());
        assertThat(recievedProgress).isEqualTo(progress);
        recievedProgress = courseProgressService.getChapterProgress("new user", chapter.getId());
        assertThat(recievedProgress).isEqualTo(null);
    }

    @Test
    void shouldGetModuleProgress() {
        Module module = new Module(UUID.randomUUID(), "module 1", List.of());
        Progress progress = new Progress(10, 5);
        when(courseProgressRepository.findModuleProgress("admin", module.getId())).thenReturn(progress);
        Progress recievedProgress = courseProgressService.getModuleProgress("admin", module.getId());
        assertThat(recievedProgress).isEqualTo(progress);
        recievedProgress = courseProgressService.getModuleProgress("new user", module.getId());
        assertThat(recievedProgress).isEqualTo(null);
    }

    @Test
    void shouldPostQuestionAnswer() {
        Question question1 = new SingleQuestion(0, List.of(new Option(0, "option 1"), new Option(1, "option 2")));
        Question question2 = new MultiQuestion(1, List.of(new Option(0, "option 1"), new Option(1, "option 2")));
        Question question3 = new TextQuestion(2, "text question");
        LessonContent lessonContent = new SurveyLessonContent(List.of(question1, question2, question3));
        Lesson lesson = new Lesson(UUID.randomUUID(), "lesson 1", 0, "SURVEY", lessonContent, UUID.randomUUID());
        QuestionDetails details1 = new SingleQuestionDetails(0, 1);
        QuestionDetails details2 = new MultiQuestionDetails(1, List.of(0, 1));
        QuestionDetails details3 = new TextQuestionDetails(2, "text answer");
        LessonProgress lessonProgress = new LessonProgress(UUID.randomUUID(), "admin", lesson.getId(), null, new SurveyProgressDetails());
        when(lessonRepository.findLessonByLessonId(lesson.getId())).thenReturn(lesson);
        when(courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId("admin", lesson.getId())).thenAnswer(invocation -> lessonProgress.getCompletedAt() != null
                ? Optional.empty()
                : Optional.of(lessonProgress));
        when(courseProgressRepository.save(lessonProgress)).thenReturn(null);
        assertThat(courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId("admin", lesson.getId()).orElse(null)).isEqualTo(lessonProgress);
        courseProgressService.postQuestionAnswer("admin", lesson.getId(), details1);
        assertThat(courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId("admin", lesson.getId()).orElse(null)).isEqualTo(lessonProgress);
        courseProgressService.postQuestionAnswer("admin", lesson.getId(), details2);
        assertThat(courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId("admin", lesson.getId()).orElse(null)).isEqualTo(lessonProgress);
        courseProgressService.postQuestionAnswer("admin", UUID.randomUUID(), details3);
        assertThat(courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId("admin", lesson.getId()).orElse(null)).isEqualTo(lessonProgress);
        courseProgressService.postQuestionAnswer("new user", lesson.getId(), details3);
        assertThat(courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId("admin", lesson.getId()).orElse(null)).isEqualTo(lessonProgress);
        courseProgressService.postQuestionAnswer("admin", lesson.getId(), details2);
        assertThat(courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId("admin", lesson.getId()).orElse(null)).isEqualTo(lessonProgress);
        System.out.println(courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId("admin", lesson.getId()));
        courseProgressService.postQuestionAnswer("admin", lesson.getId(), details3);
        System.out.println(courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId("admin", lesson.getId()));
        assertThat(courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId("admin", lesson.getId()).orElse(null)).isEqualTo(null);
    }
}
