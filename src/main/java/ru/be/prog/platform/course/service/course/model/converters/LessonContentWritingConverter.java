package ru.be.prog.platform.course.service.course.model.converters;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.LessonContent;

@WritingConverter
@RequiredArgsConstructor
public class LessonContentWritingConverter implements Converter<LessonContent, String> {

    private final ObjectMapper mapper;

    @SneakyThrows
    @Override
    public String convert(LessonContent source) {
        return mapper.writeValueAsString(source);
    }
}
