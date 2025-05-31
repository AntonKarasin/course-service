package ru.be.prog.platform.course.service.common;

import org.junit.jupiter.api.TestInstance;
import org.springframework.boot.test.context.SpringBootTest;

@IntegrationTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(
        classes = PostgresConfiguration.class
)
public class AbstractIntegrationTest extends AbstractSpringTest {
}
