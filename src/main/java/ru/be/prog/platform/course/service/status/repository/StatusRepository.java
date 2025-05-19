package ru.be.prog.platform.course.service.status.repository;


import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.be.prog.platform.course.service.status.model.entity.Status;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface StatusRepository extends CrudRepository<Status, UUID> {

    @Query("SELECT st FROM Status st WHERE st.id = :id")
    Optional<Status> findByUserId(@Param("id") UUID id);
}
