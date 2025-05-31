package ru.be.prog.platform.course.service.course.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.be.prog.platform.course.service.course.model.dto.Progress;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Lesson;
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgress;
import ru.be.prog.platform.course.service.course.model.entity.progress.UserProgress;
import ru.be.prog.platform.course.service.course.repository.CourseProgressRepository;
import ru.be.prog.platform.course.service.course.repository.LessonRepository;
import ru.be.prog.platform.course.service.course.repository.UserProgressRepository;

import java.util.Optional;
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
}
