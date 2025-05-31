package ru.be.prog.platform.course.service.course.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.be.prog.platform.course.service.course.model.entity.progress.UserProgress;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserProgressRepository extends CrudRepository<UserProgress, UUID> {

    Optional<UserProgress> findByUserIdAndModuleId(String userId, UUID moduleId);
}
