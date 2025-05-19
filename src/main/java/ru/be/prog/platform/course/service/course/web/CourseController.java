package ru.be.prog.platform.course.service.course.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.be.prog.platform.course.service.generated.api.CourseApi;
import ru.be.prog.platform.course.service.generated.model.*;
import ru.be.prog.platform.course.service.course.service.CourseService;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class CourseController implements CourseApi {

    private final CourseService courseService;

    @Override
    public ResponseEntity<ModuleDto> courseModule(String userId, UUID moduleId) {
        ModuleDto module = courseService.getTest();

        return ResponseEntity.ok(module);
    }

    @Override
    public ResponseEntity<SubchapterDto> courseSubchapter(String userId, UUID moduleId, UUID subchapterId) {
        SubchapterDto subchapter = courseService.getUserSubchapter(userId, subchapterId);

        return ResponseEntity.ok(subchapter);
    }
}
