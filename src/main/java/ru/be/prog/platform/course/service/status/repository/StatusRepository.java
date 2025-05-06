package ru.be.prog.platform.course.service.status.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import ru.be.prog.platform.course.service.status.module.entity.Status;

import java.util.Optional;
import java.util.UUID;

public interface StatusRepository extends CrudRepository<Status, UUID> {
    @Query("SELECT st FROM Status st WHERE st.userId = :userId")
    Optional<Status> findByUserId(@Param("userId") UUID userId);
}
