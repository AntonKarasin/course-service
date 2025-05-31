package ru.be.prog.platform.course.service.course.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Subchapter;

import java.util.UUID;

@Repository
public interface SubchapterRepository extends CrudRepository<Subchapter, UUID> {

    @Query("""
            SELECT
                s.id,
                s.title,
                s.position,
                s.chapter_id
            FROM lessons l
            	LEFT JOIN subchapters s ON s.id = l.subchapter_id
            WHERE l.id = :lessonId
            """)
    Subchapter findByLessonId(UUID lessonId);
}
