package ru.be.prog.platform.course.service.course.model.converters;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.postgresql.util.PGobject;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;
import ru.be.prog.platform.course.service.course.model.entity.lesson.content.LessonContent;

@WritingConverter
@RequiredArgsConstructor
public class LessonContentWritingConverter implements Converter<LessonContent, PGobject> {

    private final ObjectMapper mapper;

    @SneakyThrows
    @Override
    public PGobject convert(LessonContent source) {
        try {
            PGobject jsonObject = new PGobject();
            jsonObject.setType("jsonb");
            jsonObject.setValue(mapper.writeValueAsString(source));
            return jsonObject;
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
