package ru.be.prog.platform.course.service.course.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Chapter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Lesson;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Module;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Subchapter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.LessonContent;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.survey.SurveyLessonContent;
import ru.be.prog.platform.course.service.course.model.entity.progress.UserProgress;
import ru.be.prog.platform.course.service.generated.model.*;
import ru.be.prog.platform.course.service.course.model.dto.Progress;
import ru.be.prog.platform.course.service.course.repository.CourseInitializer;
import ru.be.prog.platform.course.service.course.repository.ModuleRepository;
import ru.be.prog.platform.course.service.course.repository.SubchapterRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final ModuleRepository moduleRepository;
    private final SubchapterRepository subchapterRepository;

    private final CourseInitializer courseInitializer;

    private final CourseProgressService courseProgressService;

    @PostConstruct
    public void test() {
        getUserModule(courseInitializer.INITIAL_USER_ID, courseInitializer.INITIAL_MODULE_ID);
    }

    public ModuleDto getTest() {
        return getUserModule(courseInitializer.INITIAL_USER_ID, courseInitializer.INITIAL_MODULE_ID);
    }

    public ModuleDto getUserModule(String userId, UUID moduleId) {
        Module module = moduleRepository.findById(moduleId).orElseThrow(() -> new RuntimeException("Module not found"));

        return new ModuleDto(
                module.getId(),
                module.getTitle(),
                module.getChapters().stream().map(chapter -> chapterToDto(userId, chapter)).toList(),
                getModuleProgress(userId, module.getId())
        );
    }

    public SubchapterDto getUserSubchapter(String userId, UUID subchapterId) {
        Subchapter subchapter = subchapterRepository.findById(subchapterId)
                .orElseThrow(() -> new RuntimeException("Subchapter not found"));

        return subchapterToDto(userId, subchapter);
    }

    private ModuleProgressDto getModuleProgress(String userId, UUID moduleId) {
        UserProgress userProgress = courseProgressService.getUserProgress(userId, moduleId);
        Progress moduleProgress = courseProgressService.getModuleProgress(userId, moduleId);
        Subchapter subchapter = subchapterRepository.findByLessonId(userProgress.getCurrentLessonId());

        return new ModuleProgressDto(
                subchapterToDto(userId, subchapter),
                userProgress.getCurrentLessonId(),
                progressToDto(moduleProgress)
        );
    }

    private ProgressDto progressToDto(Progress progress) {
        return new ProgressDto(
                progress.completed(),
                progress.total()
        );
    }

    private ChapterDto chapterToDto(String userId, Chapter chapter) {
        Progress progress = courseProgressService.getChapterProgress(userId, chapter.getId());

        return new ChapterDto(
                chapter.getId(),
                chapter.getTitle(),
                chapter.getSubchapters().stream().map(subchapter -> subchapterToShortDto(userId, subchapter)).toList(),
                progressToDto(progress)
        );
    }

    private SubchapterShortDto subchapterToShortDto(String userId, Subchapter subchapter) {
        Progress progress = courseProgressService.getSubchapterProgress(userId, subchapter.getId());

        return new SubchapterShortDto(
                subchapter.getId(),
                subchapter.getTitle(),
                progressToDto(progress)
        );
    }

    private SubchapterDto subchapterToDto(String userId, Subchapter subchapter) {
        Progress progress = courseProgressService.getSubchapterProgress(userId, subchapter.getId());

        return new SubchapterDto(
                subchapter.getId(),
                subchapter.getTitle(),
                subchapter.getLessons().stream().map(lesson -> lessonToDto(userId, lesson)).toList(),
                progressToDto(progress)
        );
    }

    private LessonDto lessonToDto(String userId, Lesson lesson) {
        String lessonProgress = courseProgressService.getLessonProgress(userId, lesson.getId())
                .map(it -> it.getCompletedAt() != null ? it.getCompletedAt().toString() : "")
                .orElse(null);
        LessonDto lessonDto = new LessonDto(
                lesson.getId(),
                lesson.getTitle(),
                LessonDto.TypeEnum.fromValue(lesson.getType()),
                lessonContentToDto(lesson.getContent())
        );

        lessonDto.setCompletedAt(lessonProgress);

        return lessonDto;
    }

    private LessonContentDto lessonContentToDto(LessonContent content) {
        return switch (content) {
            case SurveyLessonContent survey -> surveyLessonContentToDto(survey);
            default -> throw new IllegalArgumentException("Not supported Lesson type: " + content.getClass());
        };
    }

    private SurveyLessonContentDto surveyLessonContentToDto(SurveyLessonContent survey) {
        return new SurveyLessonContentDto();
    }
}
