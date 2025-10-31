package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.QuestionDto;
import com.korean.learningapp.services.QuestionService;
import com.korean.learningapp.utils.CustomResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/users/contents/{contentId}/questions")
    public ResponseEntity<?> getAllQuestionByContent(@PathVariable(name = "contentId") Long contentId) {
        List<QuestionDto> resp = questionService.getAllByContent(contentId);

        return CustomResponse.success(HttpStatus.OK, resp);
    }

    @PostMapping("/admin/contents/{contentId}/questions")
    public ResponseEntity<?> saveOneQuestionToContent(@PathVariable(name = "contentId") Long contentId,
                                                      @RequestPart(value = "question", required = true) QuestionDto questionDto,
                                                      @RequestPart(value = "questionMedia", required = false) MultipartFile file) throws IOException {
        QuestionDto resp = questionService.saveOneToContent(contentId, questionDto, file);

        return CustomResponse.success(HttpStatus.OK, resp);
    }
}
