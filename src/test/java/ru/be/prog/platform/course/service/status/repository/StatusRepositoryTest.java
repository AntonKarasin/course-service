package ru.be.prog.platform.course.service.status.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.relational.core.conversion.DbActionExecutionException;
import ru.be.prog.platform.course.service.common.AbstractIntegrationTest;
import ru.be.prog.platform.course.service.course.model.entity.lesson.Module;
import ru.be.prog.platform.course.service.course.repository.ModuleRepository;
import ru.be.prog.platform.course.service.status.model.entity.Status;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatNoException;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


public class StatusRepositoryTest extends AbstractIntegrationTest {

    @Autowired
    private StatusRepository statusRepository;
    @Autowired
    private ModuleRepository moduleRepository;

    @Test
    void shouldSaveAll() {
        Module savedM1 = moduleRepository.save(new Module("first"));
        Module savedM2 = moduleRepository.save(new Module("second"));

        UUID first_id = savedM1.getId();
        UUID second_id = savedM2.getId();

        Status s1 = Status.builder()
                .date(LocalDateTime.now())
                .text("Test 1")
                .userId(UUID.randomUUID())
                .moduleId(first_id)
                .build();

        Status s2 = new Status();
        s2.setText("Test 2");
        s2.setDate(LocalDateTime.now());
        s2.setUserId(UUID.randomUUID());
        s2.setModuleId(second_id);

        List<Status> statuses = List.of(s1, s2);

        Iterable<Status> savedStatuses = statusRepository.saveAll(statuses);


        assertThat(savedStatuses).hasSize(2);
        assertThat(statusRepository.findAll()).hasSize(2);
    }

    @Test
    void shouldDeleteAll() {
        Module module = moduleRepository.save(new Module("Test Module"));
        Status s1 = statusRepository.save(
                Status.builder()
                        .date(LocalDateTime.now())
                        .text("Test 1")
                        .userId(UUID.randomUUID())
                        .moduleId(module.getId())
                        .build()
        );
        Status s2 = statusRepository.save(
                Status.builder()
                        .date(LocalDateTime.now())
                        .text("Test 2")
                        .userId(UUID.randomUUID())
                        .moduleId(module.getId())
                        .build()
        );
        assertThat(statusRepository.findAll()).hasSize(2);
        statusRepository.deleteAll();
        assertThat(statusRepository.findAll()).isEmpty();
        assertThat(moduleRepository.findById(module.getId())).isPresent();
    }

    @Test
    void shouldDeleteStatusById() {
        Module module = moduleRepository.save(new Module("Test Module"));
        Status status = statusRepository.save(
                Status.builder()
                        .date(LocalDateTime.now())
                        .text("Test Delete")
                        .userId(UUID.randomUUID())
                        .moduleId(module.getId())
                        .build()
        );
        statusRepository.deleteById(status.getId());
        assertThat(statusRepository.findById(status.getId())).isEmpty();
        assertThat(moduleRepository.findById(module.getId())).isPresent();
    }

    @Test
    void shouldNotThrowWhenDeletingNonExistingId() {
        UUID nonExistingId = UUID.randomUUID();
        assertThatNoException()
                .isThrownBy(() -> statusRepository.deleteById(nonExistingId));
    }

    @Test
    void shouldThrowWhenUpdatingNonExistingEntity() {
        UUID nonExistingId = UUID.randomUUID();
        Module module = moduleRepository.save(new Module("Test Module"));

        Status status = Status.builder()
                .id(nonExistingId)
                .date(LocalDateTime.now())
                .text("Updated Text")
                .userId(UUID.randomUUID())
                .moduleId(module.getId())
                .build();

        assertThatThrownBy(() -> statusRepository.save(status))
                .isInstanceOf(DbActionExecutionException.class)
                .hasMessageContaining("Failed to execute DbAction.UpdateRoot");
    }
}
