package ru.be.prog.platform.course.service.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.core.convert.JdbcCustomConversions;
import ru.be.prog.platform.course.service.course.model.converters.LessonContentReadingConverter;
import ru.be.prog.platform.course.service.course.model.converters.LessonContentWritingConverter;
import ru.be.prog.platform.course.service.course.model.converters.LessonProgressDetailsReadingConverter;
import ru.be.prog.platform.course.service.course.model.converters.LessonProgressDetailsWritingConverter;

import java.util.List;

@Configuration
public class JdbcConfig {

    @Bean
    public JdbcCustomConversions jdbcCustomConversions(ObjectMapper mapper) {
        return new JdbcCustomConversions(List.of(
                new LessonContentWritingConverter(mapper),
                new LessonContentReadingConverter(mapper),
                new LessonProgressDetailsWritingConverter(mapper),
                new LessonProgressDetailsReadingConverter(mapper)
        ));
    }
}
