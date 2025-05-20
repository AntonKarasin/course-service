package ru.be.prog.platform.course.service.common;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

@Tag("integration-test")
@EnabledIfSystemProperty(named = "spring.profiles.active", matches = "integration-test")
public @interface IntegrationTest {
}
