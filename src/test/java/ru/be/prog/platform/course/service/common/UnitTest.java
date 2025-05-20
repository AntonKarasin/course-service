package ru.be.prog.platform.course.service.common;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

@Tag("unit-test")
@EnabledIfSystemProperty(named = "spring.profiles.active", matches = "unit-test")
public @interface UnitTest {
}
