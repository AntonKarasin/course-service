package ru.be.prog.platform.course.service.course.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Module;

import java.util.UUID;

@Repository
public interface ModuleRepository extends CrudRepository<Module, UUID> {

}
