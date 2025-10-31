package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.CourseDto;
import com.korean.learningapp.services.CourseService;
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
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/public/courses")
    public ResponseEntity<?> getAllCourses() {
        List<CourseDto> response = courseService.getAllCourses();

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/admin/courses")
    public ResponseEntity<?> addCourse(@Valid @RequestPart(name = "course") CourseDto course,@RequestPart(name = "file") MultipartFile file) throws IOException {
        CourseDto response = courseService.saveCourse(course, file);

        return CustomResponse.success(HttpStatus.OK, response);
    }
}
