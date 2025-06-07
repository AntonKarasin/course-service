package ru.be.prog.platform.course.service.course.model.converters;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.postgresql.util.PGobject;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;
import ru.be.prog.platform.course.service.course.model.entity.progress.LessonProgressDetails;

import java.sql.SQLException;


@WritingConverter
@RequiredArgsConstructor
public class LessonProgressDetailsWritingConverter implements Converter<LessonProgressDetails, PGobject> {

    private final ObjectMapper objectMapper;

    @SneakyThrows
    @Override
    public PGobject convert(LessonProgressDetails source) {
        try {
            PGobject pgObject = new PGobject();
            pgObject.setType("jsonb");
            pgObject.setValue(objectMapper.writeValueAsString(source));
            return pgObject;
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize LessonProgressDetails to JSON", e);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create PGobject for LessonProgressDetails", e);
        }
    }
}
