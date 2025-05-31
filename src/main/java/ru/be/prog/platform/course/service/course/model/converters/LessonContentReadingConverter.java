package ru.be.prog.platform.course.service.course.model.converters;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.LessonContent;

@ReadingConverter
@RequiredArgsConstructor
public class LessonContentReadingConverter implements Converter<String, LessonContent> {

    private final ObjectMapper mapper;

    @SneakyThrows
    @Override
    public LessonContent convert(String source) {
        return mapper.readValue(source, LessonContent.class);
    }
}
