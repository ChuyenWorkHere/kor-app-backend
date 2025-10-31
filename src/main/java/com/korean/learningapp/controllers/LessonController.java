package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.CourseDto;
import com.korean.learningapp.payload.LessonDto;
import com.korean.learningapp.services.LessonService;
import com.korean.learningapp.utils.CustomResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class LessonController {

    @Autowired
    private LessonService lessonService;

    @GetMapping("/users/{courseSlug}/lessons")
    public ResponseEntity<?> getAllLessonsByCourseSlug(@PathVariable String courseSlug) {
        List<LessonDto> response = lessonService.getAllLessonsByCourseSlug(courseSlug);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @GetMapping("/users/lessons/{lessonSlug}")
    public ResponseEntity<?> getLessonBySlug(@PathVariable(name = "lessonSlug") String lessonSlug) {
        LessonDto response = lessonService.getLessonBySlug(lessonSlug);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/admin/lessons")
    public ResponseEntity<?> addLesson(@Valid @RequestPart(name = "lesson") LessonDto lessonDto, @RequestPart(name = "file") MultipartFile file) throws IOException {
        LessonDto response = lessonService.saveLesson(lessonDto, file);

        return CustomResponse.success(HttpStatus.OK, response);
    }

}
