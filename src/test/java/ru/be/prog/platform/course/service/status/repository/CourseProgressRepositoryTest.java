package ru.be.prog.platform.course.service.status.repository;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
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
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgressDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.SurveyProgressDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.MultiQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.SingleQuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.question.TextQuestionDetails;
import ru.be.prog.platform.course.service.course.repository.*;
import ru.be.prog.platform.course.service.status.model.entity.Status;

import java.time.LocalDateTime;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

public class CourseProgressRepositoryTest extends AbstractIntegrationTest {
    @Autowired
    CourseProgressRepository courseProgressRepository;
    @Autowired
    ModuleRepository moduleRepository;
    @Autowired
    ChapterRepository chapterRepository;
    @Autowired
    SubchapterRepository subchapterRepository;
    @Autowired
    LessonRepository lessonRepository;
    @BeforeEach
    void repositoryInit() {
        Module savedM1 = moduleRepository.save(new Module("module 1"));

        Chapter savedC1 = chapterRepository.save(new Chapter("chapter 1", 0, savedM1.getId()));
        Chapter savedC2 = chapterRepository.save(new Chapter("chapter 2", 0, savedM1.getId()));

        Subchapter savedSc1 = subchapterRepository.save(new Subchapter("subchapter 1", 0, savedC1.getId()));
        Subchapter savedSc2 = subchapterRepository.save(new Subchapter("subchapter 2", 0, savedC1.getId()));
        Subchapter savedSc3 = subchapterRepository.save(new Subchapter("subchapter 1", 0, savedC2.getId()));

        Question sq1 = new SingleQuestion(0, Arrays.asList(new Option(0, "option 1"), new Option(1, "option 2")));
        Question sq2 = new SingleQuestion(1, Arrays.asList(new Option(0, "option 1"), new Option(1, "option 2")));
        Question mq1 = new MultiQuestion(2, Arrays.asList(new Option(0, "option 1"), new Option(1, "option 2")));
        Question mq2 = new MultiQuestion(4, Arrays.asList(new Option(0, "option 1"), new Option(1, "option 2")));
        Question tq1 = new TextQuestion(5, "text question 1");
        Question tq2 = new TextQuestion(6, "text question 2");

        List<Question> questions1 = Arrays.asList(sq1, mq1, tq1);
        List<Question> questions2 = Arrays.asList(sq2, mq2, tq2);

        LessonContent lc1 = new SurveyLessonContent(questions1);
        LessonContent lc2 = new SurveyLessonContent(questions2);
        LessonContent lc3 = new SurveyLessonContent();
        LessonContent lc4 = new SurveyLessonContent();
        LessonContent lc5 = new SurveyLessonContent();

        Lesson savedL1 = lessonRepository.save(new Lesson("lesson 1", 0, "SURVEY", lc1, savedSc1.getId()));
        Lesson savedL2 = lessonRepository.save(new Lesson("lesson 2", 0, "SURVEY", lc2, savedSc1.getId()));
        Lesson savedL3 = lessonRepository.save(new Lesson("lesson 1", 0, "SURVEY", lc3, savedSc2.getId()));
        Lesson savedL4 = lessonRepository.save(new Lesson("lesson 2", 0, "SURVEY", lc4, savedSc2.getId()));
        Lesson savedL5 = lessonRepository.save(new Lesson("lesson 2", 0, "SURVEY", lc5, savedSc3.getId()));


        LessonProgressDetails lpd1 = new SurveyProgressDetails();
        LessonProgressDetails lpd2 = new SurveyProgressDetails();
        LessonProgressDetails lpd3 = new SurveyProgressDetails();
        LessonProgressDetails lpd4 = new SurveyProgressDetails();
        LessonProgressDetails lpd5 = new SurveyProgressDetails();

        LessonProgress lp1 = new LessonProgress("admin", savedL1.getId(), lpd1);
        LessonProgress lp2 = new LessonProgress("admin", savedL2.getId(), lpd2);
        LessonProgress lp3 = new LessonProgress("admin", savedL3.getId(), lpd3);
        LessonProgress lp4 = new LessonProgress("admin", savedL4.getId(), lpd4);
        LessonProgress lp5 = new LessonProgress("admin", savedL5.getId(), lpd5);

        List<LessonProgress> lessons_progress = List.of(lp1, lp2, lp3, lp4, lp5);

        courseProgressRepository.saveAll(lessons_progress);
    }

    @Test
    void shouldSaveAll() {
        Iterable<LessonProgress> allSavedProgress = courseProgressRepository.findAll();
        assertThat(allSavedProgress).hasSize(5);
    }

    @Test
    void shouldDeleteAll() {
        Iterable<LessonProgress> allSavedProgress = courseProgressRepository.findAll();
        assertThat(allSavedProgress).hasSize(5);
        courseProgressRepository.deleteAll();
        allSavedProgress = courseProgressRepository.findAll();
        assertThat(allSavedProgress).hasSize(0);
    }

    @Test
    void shouldFindByUserIdAndLessonId() {
        Iterable<LessonProgress> allSavedProgress = courseProgressRepository.findAll();
        LessonProgress lp_expected = allSavedProgress.iterator().next();
        Optional<LessonProgress> lp = courseProgressRepository.findByUserIdAndLessonId(lp_expected.getUserId(), lp_expected.getLessonId());
        LessonProgress lp_result = lp.orElse(null);
        assertThat(lp_result).isEqualTo(lp_expected);
    }

    @Test
    void shouldFindUnfinishedLessonProgressByUserIdLessonId() {
        Iterable<LessonProgress> allSavedProgress = courseProgressRepository.findAll();
        Iterator<LessonProgress> allSavedProgressIter = allSavedProgress.iterator();
        LessonProgress lpExpectedFirst = allSavedProgressIter.next();
        Optional<LessonProgress> lpFirst = courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId(lpExpectedFirst.getUserId(), lpExpectedFirst.getLessonId());
        LessonProgress lpResultFirst = lpFirst.orElse(null);
        // Проверяем, что строка таблцы lesson_progress, для которой не был завершен опросник, успешно обнаруживается
        assertThat(lpResultFirst).isEqualTo(lpExpectedFirst);
        LessonProgress lpSecond = allSavedProgressIter.next();
        SurveyProgressDetails spd = (SurveyProgressDetails)lpSecond.getDetails();
        // Имитируем добавление ответов во вторую запись таблицы lesson_progress
        QuestionDetails answer_1 = new SingleQuestionDetails(0, 0);
        QuestionDetails answer_2 = new MultiQuestionDetails(0, Arrays.asList(0, 1));
        QuestionDetails answer_3 = new TextQuestionDetails(0, "answer");
        spd.addAnswer(answer_1);
        spd.addAnswer(answer_2);
        spd.addAnswer(answer_3);
        lpSecond.setCompletedAt(LocalDateTime.now());
        // Сохраняем изменения
        courseProgressRepository.save(lpSecond);
        LessonProgress lpResultSecond = courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId(lpSecond.getUserId(), lpSecond.getLessonId()).orElse(null);
        assertThat(lpResultSecond).isEqualTo(null);
    }

    @Test
    void shouldFindSubchapterProgress() {
        Iterable<LessonProgress> allSavedProgress = courseProgressRepository.findAll();
        Iterator<LessonProgress> allSavedProgressIter = allSavedProgress.iterator();
        LessonProgress lpFirst = allSavedProgressIter.next();
        // Проверяем, что строка таблцы lesson_progress, для которой не был завершен опросник, успешно обнаруживается
        LessonProgress lpSecond = allSavedProgressIter.next();
        SurveyProgressDetails spd = (SurveyProgressDetails)lpSecond.getDetails();
        // Имитируем добавление ответов во вторую запись таблицы lesson_progress
        QuestionDetails answer_1 = new SingleQuestionDetails(0, 0);
        QuestionDetails answer_2 = new MultiQuestionDetails(0, Arrays.asList(0, 1));
        QuestionDetails answer_3 = new TextQuestionDetails(0, "answer");
        spd.addAnswer(answer_1);
        spd.addAnswer(answer_2);
        spd.addAnswer(answer_3);
        lpSecond.setCompletedAt(LocalDateTime.now());
        courseProgressRepository.save(lpSecond);
        Subchapter subchapter = subchapterRepository.findByLessonId(lpFirst.getLessonId());
        Progress resultProgress = courseProgressRepository.findSubchapterProgress("admin", subchapter.getId());
        Progress expectedProgress = new Progress(2, 1);
        assertThat(resultProgress).isEqualTo(expectedProgress);
    }

    @Test
    void shouldFindChapterProgress() {
        Iterable<LessonProgress> allSavedProgress = courseProgressRepository.findAll();
        Iterator<LessonProgress> allSavedProgressIter = allSavedProgress.iterator();
        LessonProgress lpFirst = allSavedProgressIter.next();
        // Проверяем, что строка таблцы lesson_progress, для которой не был завершен опросник, успешно обнаруживается
        LessonProgress lpSecond = allSavedProgressIter.next();
        SurveyProgressDetails spd = (SurveyProgressDetails)lpSecond.getDetails();
        // Имитируем добавление ответов во вторую запись таблицы lesson_progress
        QuestionDetails answer_1 = new SingleQuestionDetails(0, 0);
        QuestionDetails answer_2 = new MultiQuestionDetails(0, Arrays.asList(0, 1));
        QuestionDetails answer_3 = new TextQuestionDetails(0, "answer");
        spd.addAnswer(answer_1);
        spd.addAnswer(answer_2);
        spd.addAnswer(answer_3);
        lpSecond.setCompletedAt(LocalDateTime.now());
        courseProgressRepository.save(lpSecond);
        Subchapter subchapter = subchapterRepository.findByLessonId(lpFirst.getLessonId());
        Progress resultProgress = courseProgressRepository.findChapterProgress("admin", subchapter.getChapterId());
        Progress expectedProgress = new Progress(4, 1);
        assertThat(resultProgress).isEqualTo(expectedProgress);
    }
    @Test
    void shouldFindModuleProgress() {
        Iterable<LessonProgress> allSavedProgress = courseProgressRepository.findAll();
        Iterator<LessonProgress> allSavedProgressIter = allSavedProgress.iterator();
        LessonProgress lpFirst = allSavedProgressIter.next();
        // Проверяем, что строка таблцы lesson_progress, для которой не был завершен опросник, успешно обнаруживается
        LessonProgress lpSecond = allSavedProgressIter.next();
        SurveyProgressDetails spd = (SurveyProgressDetails)lpSecond.getDetails();
        // Имитируем добавление ответов во вторую запись таблицы lesson_progress
        QuestionDetails answer_1 = new SingleQuestionDetails(0, 0);
        QuestionDetails answer_2 = new MultiQuestionDetails(0, Arrays.asList(0, 1));
        QuestionDetails answer_3 = new TextQuestionDetails(0, "answer");
        spd.addAnswer(answer_1);
        spd.addAnswer(answer_2);
        spd.addAnswer(answer_3);
        lpSecond.setCompletedAt(LocalDateTime.now());
        courseProgressRepository.save(lpSecond);
        Subchapter subchapter = subchapterRepository.findByLessonId(lpFirst.getLessonId());
        Chapter chapter = chapterRepository.findById(subchapter.getChapterId()).orElse(null);
        Assertions.assertNotNull(chapter);
        Progress resultProgress = courseProgressRepository.findModuleProgress("admin", chapter.getModuleId());
        Progress expectedProgress = new Progress(5, 1);
        assertThat(resultProgress).isEqualTo(expectedProgress);
    }
}
