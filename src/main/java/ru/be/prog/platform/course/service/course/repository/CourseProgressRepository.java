package ru.be.prog.platform.course.service.course.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.be.prog.platform.course.service.course.model.dto.Progress;
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgress;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CourseProgressRepository extends CrudRepository<LessonProgress, UUID> {

    @Query("""
            SELECT
                lp.id,
                lp.user_id,
                lp.lesson_id,
                lp.completed_at,
                lp.details
            FROM lesson_progress lp
            WHERE lp.lesson_id = :lessonId AND lp.user_id = :userId
            """)
    Optional<LessonProgress> findByUserIdAndLessonId(String userId, UUID lessonId);

    @Query("""
            SELECT lp.*
            FROM lesson_progress lp
            WHERE lp.lesson_id = :lessonId
            AND lp.user_id = :userId
            AND lp.completed_at IS NULL
            """)
    Optional<LessonProgress> findUnfinishedLessonProgressByUserIdLessonId(String userId, UUID lessonId);

    @Query("""
            SELECT
            	COUNT(l.id) AS total,
            	COUNT(CASE WHEN lp.completed_at IS NOT NULL THEN 1 END) AS completed
            FROM subchapters s
                LEFT JOIN lessons l ON s.id = l.subchapter_id
                LEFT JOIN lesson_progress lp ON lp.lesson_id = l.id AND lp.user_id = :userId
            WHERE s.id = :subchapterId
            """)
    Progress findSubchapterProgress(String userId, UUID subchapterId);

    @Query("""
            SELECT
                COUNT(l.id) AS total,
                COUNT(CASE WHEN lp.completed_at IS NOT NULL THEN 1 END) AS completed
            FROM chapters c
                LEFT JOIN subchapters s ON c.id = s.chapter_id
                LEFT JOIN lessons l ON s.id = l.subchapter_id
                LEFT JOIN lesson_progress lp ON lp.lesson_id = l.id AND lp.user_id = :userId
            WHERE c.id = :chapterId;
            """)
    Progress findChapterProgress(String userId, UUID chapterId);

    @Query("""
            SELECT
                COUNT(l.id) AS total,
                COUNT(CASE WHEN lp.completed_at IS NOT NULL THEN 1 END) AS completed
            FROM modules m
                LEFT JOIN chapters c ON m.id = c.module_id
                LEFT JOIN subchapters s ON c.id = s.chapter_id
                LEFT JOIN lessons l ON s.id = l.subchapter_id
                LEFT JOIN lesson_progress lp ON lp.lesson_id = l.id AND lp.user_id = :userId
            WHERE m.id = :moduleId;
            """)
    Progress findModuleProgress(String userId, UUID moduleId);
}
