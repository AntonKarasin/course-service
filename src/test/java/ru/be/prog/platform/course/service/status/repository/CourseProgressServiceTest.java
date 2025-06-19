package ru.be.prog.platform.course.service.status.repository;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.be.prog.platform.course.service.course.repository.CourseProgressRepository;
import ru.be.prog.platform.course.service.course.service.CourseProgressService;

@ExtendWith(MockitoExtension.class)
public class CourseProgressServiceTest {
    @Mock
    private CourseProgressRepository courseProgressRepository;

    @InjectMocks
    private CourseProgressService courseProgressService;
}
