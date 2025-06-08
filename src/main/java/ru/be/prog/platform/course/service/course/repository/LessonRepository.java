package ru.be.prog.platform.course.service.course.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Lesson;

import java.util.UUID;

@Repository
public interface LessonRepository extends CrudRepository<Lesson, UUID> {

    @Query("""
            SELECT
                l.id,
                l.title,
                l.position,
                l.type,
                l.content,
                l.subchapter_id
            FROM modules m
                LEFT JOIN chapters c ON m.id = c.module_id AND c.position = 1
                LEFT JOIN subchapters s ON c.id = s.chapter_id AND s.position = 1
                LEFT JOIN lessons l ON s.id = l.subchapter_id AND l.position = 1
            WHERE m.id = :moduleId
            """)
    Lesson findFirstModuleLesson(UUID moduleId);

    @Query("""
            SELECT l.*
            FROM lessons l
            l.id = lesson_id
            """)
    Lesson findLessonByLessonId(UUID lessonId);
}
