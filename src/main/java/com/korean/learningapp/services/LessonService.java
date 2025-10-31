package com.korean.learningapp.services;

import com.korean.learningapp.payload.LessonDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface LessonService {

    List<LessonDto> getAllLessonsByCourseSlug(String courseSlug);

    LessonDto getLessonBySlug(String lessonSlug);

    LessonDto saveLesson(LessonDto lessonDto, MultipartFile file) throws IOException;


}
