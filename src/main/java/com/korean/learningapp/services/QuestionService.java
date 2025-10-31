package com.korean.learningapp.services;

import com.korean.learningapp.payload.QuestionDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface QuestionService {

    List<QuestionDto> saveAllToContent(Long contentId, List<QuestionDto> questions,
                                       List<MultipartFile> file, List<Long> questionMediaIds);

    QuestionDto saveOneToContent(Long contentId, QuestionDto question,
                                 MultipartFile file) throws IOException;

    List<QuestionDto> getAllByContent(Long contentId);

}
