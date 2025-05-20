package ru.be.prog.platform.course.service.status.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import ru.be.prog.platform.course.service.common.AbstractIntegrationTest;
import ru.be.prog.platform.course.service.status.model.entity.Status;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


public class StatusRepositoryTest extends AbstractIntegrationTest {

    @Autowired
    private StatusRepository statusRepository;

    @Test
    void shouldSaveAll() {
        Status s1 = Status.builder()
                .date(LocalDateTime.now())
                .text("Test 1")
                .userId(UUID.randomUUID())
                .moduleId(UUID.randomUUID())
                .build();

        Status s2 = new Status();
        s2.setText("Test 2");
        s2.setDate(LocalDateTime.now());
        s2.setUserId(UUID.randomUUID());
        s2.setModuleId(UUID.randomUUID());

        List<Status> statuses = List.of(s1, s2);

        Iterable<Status> savedStatuses = statusRepository.saveAll(statuses);


        assertThat(savedStatuses).hasSize(2);
        assertThat(statusRepository.findAll()).hasSize(2);
    }


}
