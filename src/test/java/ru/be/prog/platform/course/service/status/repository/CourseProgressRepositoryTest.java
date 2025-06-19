package ru.be.prog.platform.course.service.status.repository;

import org.springframework.beans.factory.annotation.Autowired;
import ru.be.prog.platform.course.service.common.AbstractIntegrationTest;
import ru.be.prog.platform.course.service.course.repository.CourseProgressRepository;

public class CourseProgressRepositoryTest extends AbstractIntegrationTest {
    @Autowired
    CourseProgressRepository courseProgressRepository;
}
