package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.ContentDto;
import com.korean.learningapp.payload.LessonDto;
import com.korean.learningapp.services.ContentService;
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
@RequestMapping("/api/v1/")
public class ContentController {

    @Autowired
    private ContentService contentService;

    @GetMapping("/users/lessons/{lessonSlug}/contents")
    public ResponseEntity<?> getAllContentByLessonSlug(@PathVariable(name = "lessonSlug") String lessonSlug) throws IOException {
        List<ContentDto> response = contentService.getAllContentsByLesson(lessonSlug);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/admin/lessons/{lessonSlug}/contents")
    public ResponseEntity<?> saveContent(@PathVariable(name = "lessonSlug") String lessonSlug, @RequestBody ContentDto contentDto) throws IOException {
        ContentDto response = contentService.saveContent(lessonSlug, contentDto);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/admin/contents/bulk")
    public ResponseEntity<?> addContents(@RequestBody List<ContentDto> contentDtos) throws IOException {
        List<ContentDto> response = contentService.saveAllContents(contentDtos);
        return CustomResponse.success(HttpStatus.OK, response);
    }

}
