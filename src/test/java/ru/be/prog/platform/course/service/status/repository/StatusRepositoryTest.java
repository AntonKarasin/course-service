package ru.be.prog.platform.course.service.status.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import ru.be.prog.platform.course.service.common.AbstractIntegrationTest;
import ru.be.prog.platform.course.service.course.model.entity.Module;
import ru.be.prog.platform.course.service.course.repository.ModuleRepository;
import ru.be.prog.platform.course.service.status.model.entity.Status;

import static org.assertj.core.api.Assertions.assertThat;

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


}
