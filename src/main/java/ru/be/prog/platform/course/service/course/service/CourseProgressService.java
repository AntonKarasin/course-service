package ru.be.prog.platform.course.service.course.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.be.prog.platform.course.service.course.model.dto.Progress;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Lesson;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.LessonContent;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.SurveyLessonContent;
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgress;
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgressDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.UserProgress;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.QuestionDetails;
import ru.be.prog.platform.course.service.course.model.entity.progress.survey.SurveyProgressDetails;
import ru.be.prog.platform.course.service.course.repository.CourseProgressRepository;
import ru.be.prog.platform.course.service.course.repository.LessonRepository;
import ru.be.prog.platform.course.service.course.repository.UserProgressRepository;

import javax.xml.bind.TypeConstraintException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseProgressService {

    private final CourseProgressRepository courseProgressRepository;
    private final UserProgressRepository userProgressRepository;
    private final LessonRepository lessonRepository;

    public UserProgress getUserProgress(String userId, UUID moduleId) {
        return userProgressRepository.findByUserIdAndModuleId(userId, moduleId)
                .orElseGet(() -> createNewUserProgress(userId, moduleId));
    }

    private UserProgress createNewUserProgress(String userId, UUID moduleId) {
        Lesson firstModuleLesson = lessonRepository.findFirstModuleLesson(moduleId);
        return userProgressRepository.save(new UserProgress(userId, moduleId, firstModuleLesson.getId()));
    }

    public Optional<LessonProgress> getLessonProgress(String userId, UUID lessonId) {
//        todo: cache
        return courseProgressRepository.findByUserIdAndLessonId(userId, lessonId);
    }

    public Progress getSubchapterProgress(String userId, UUID subchapterId) {
//        todo: cache
        return courseProgressRepository.findSubchapterProgress(userId, subchapterId);
    }

    public Progress getChapterProgress(String userId, UUID chapterId) {
//        todo: cache
        return courseProgressRepository.findChapterProgress(userId, chapterId);
    }

    public Progress getModuleProgress(String userId, UUID moduleId) {
//        todo: cache
        return courseProgressRepository.findModuleProgress(userId, moduleId);
    }

    public void postQuestionAnswer(String userId, UUID lessonId, QuestionDetails questionDetails) {
        Lesson lesson = lessonRepository.findLessonByLessonId(lessonId);
        if (lesson == null)
            return;
        LessonContent lessonContent = lesson.getContent();
        if (lessonContent.getType().equals("SURVEY")) {
            Set<Integer> requiredQuestionIds = ((SurveyLessonContent)lessonContent).getQuestionIds();
            assert (requiredQuestionIds.contains(questionDetails.getQuestionId()));
            Optional<LessonProgress> lessonProgressOptional = courseProgressRepository.findUnfinishedLessonProgressByUserIdLessonId(userId, lessonId);
            LessonProgress lessonProgress;
            if (lessonProgressOptional.isEmpty()) {
                SurveyProgressDetails surveyProgressDetails = new SurveyProgressDetails();
                surveyProgressDetails.addAnswer(questionDetails);
                lessonProgress = new LessonProgress(userId, lessonId, surveyProgressDetails);
            } else {
                lessonProgress = lessonProgressOptional.get();
                LessonProgressDetails details = lessonProgress.getDetails();
                assert (details.getType().equals("SURVEY"));
                ((SurveyProgressDetails)details).addAnswer(questionDetails);
            }
            assert (lessonProgress.getDetails().getType().equals("SURVEY"));
            Set<Integer> postedQuestionIds = ((SurveyProgressDetails)lessonProgress.getDetails()).getQuestionIds();
            if (postedQuestionIds.equals(requiredQuestionIds)) {
                lessonProgress.setCompletedAt(LocalDateTime.now());
            }
            courseProgressRepository.save(lessonProgress);
        } else {
            throw new TypeConstraintException("This type of lesson content is not supported");
        }
    }
}
