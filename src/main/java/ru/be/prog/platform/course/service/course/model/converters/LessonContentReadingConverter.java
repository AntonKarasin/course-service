package ru.be.prog.platform.course.service.course.model.converters;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.postgresql.util.PGobject;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.LessonContent;

import java.io.IOException;

@ReadingConverter
@RequiredArgsConstructor
public class LessonContentReadingConverter implements Converter<PGobject, LessonContent> {

    private final ObjectMapper mapper;

    @SneakyThrows
    @Override
    public LessonContent convert(PGobject source) {
        try {
            return mapper.readValue(source.getValue(), LessonContent.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
