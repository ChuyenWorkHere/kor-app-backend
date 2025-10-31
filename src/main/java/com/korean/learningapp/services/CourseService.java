package com.korean.learningapp.services;

import com.korean.learningapp.payload.CourseDto;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface CourseService {

    List<CourseDto> getAllCourses();

    CourseDto saveCourse(CourseDto course, MultipartFile file) throws IOException;
}
