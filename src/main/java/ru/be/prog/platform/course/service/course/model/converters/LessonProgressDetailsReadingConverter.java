package ru.be.prog.platform.course.service.course.model.converters;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.postgresql.util.PGobject;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgressDetails;

import java.io.IOException;

@ReadingConverter
@RequiredArgsConstructor
public class LessonProgressDetailsReadingConverter implements Converter<PGobject, LessonProgressDetails> {

    private final ObjectMapper mapper;

    @SneakyThrows
    @Override
    public LessonProgressDetails convert(PGobject source) {
        try {
            return mapper.readValue(source.getValue(), LessonProgressDetails.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
