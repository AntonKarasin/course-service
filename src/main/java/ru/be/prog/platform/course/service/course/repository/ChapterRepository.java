package ru.be.prog.platform.course.service.course.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Chapter;

import java.util.UUID;

@Repository
public interface ChapterRepository extends CrudRepository<Chapter, UUID> {
}
