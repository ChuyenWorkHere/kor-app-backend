package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.Answer;
import com.korean.learningapp.entities.Content;
import com.korean.learningapp.entities.Question;
import com.korean.learningapp.exceptions.ResourceNotFoundException;
import com.korean.learningapp.payload.AnswerDto;
import com.korean.learningapp.payload.QuestionDto;
import com.korean.learningapp.repositories.AnswerRepository;
import com.korean.learningapp.repositories.ContentRepository;
import com.korean.learningapp.repositories.QuestionRepository;
import com.korean.learningapp.services.FileService;
import com.korean.learningapp.services.QuestionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;
    private final ContentRepository contentRepository;

    private final ModelMapper mapper;
    private final FileService fileService;

    private final String uploadDir = "question/";
    @Value("${upload.base.url}")
    private String uploadBaseUrl;


    @Override
    public List<QuestionDto> saveAllToContent(Long contentId, List<QuestionDto> questions,
                                              List<MultipartFile> file, List<Long> questionMediaIds) {

        Content content = contentRepository.findById(contentId)
                .orElseThrow(() -> new ResourceNotFoundException("Nội dung bài học không tồn tại"));




        return List.of();
    }

    @Override
    public QuestionDto saveOneToContent(Long contentId, QuestionDto question, MultipartFile file) throws IOException {

        Content content = contentRepository.findById(contentId)
                .orElseThrow(() -> new ResourceNotFoundException("Nội dung bài học không tồn tại"));

        Question newQuestion = mapper.map(question, Question.class);
        newQuestion.setContent(content);

        if(file != null) {
            String fileName = fileService.uploadFile(uploadDir, file);
            newQuestion.setQuestionMedia(fileName);
        } else {
            newQuestion.setQuestionMedia(null);
        }

        Question savedQuestion = questionRepository.save(newQuestion);

        List<Answer> answers = question.getAnswers()
                .stream()
                .map(answerDto -> {
                    Answer answer = mapper.map(answerDto, Answer.class);
                    answer.setQuestion(savedQuestion);
                     return answer;
                })
                .toList();

        List<Answer> savedAnswers =  answerRepository.saveAll(answers);
        List<AnswerDto> answersResp = savedAnswers.stream()
                .map(answer -> mapper.map(answer, AnswerDto.class))
                .toList();

        QuestionDto questionResp = mapper.map(savedQuestion, QuestionDto.class);
        questionResp.setQuestionMedia(conductQuestionUploadUrl(questionResp.getQuestionMedia()));
        questionResp.setAnswers(answersResp);

        return questionResp;
    }

    @Override
    public List<QuestionDto> getAllByContent(Long contentId) {

        List<QuestionDto> questionResp = questionRepository.findAllByContent_ContentId(contentId)
                .stream()
                .map(question -> {
                    QuestionDto temp = mapper.map(question, QuestionDto.class);
                    temp.setQuestionMedia(conductQuestionUploadUrl(temp.getQuestionMedia()));
                    return temp;
                })
                .toList();

        for (int i = 0; i < questionResp.size(); i++) {
            QuestionDto temp = questionResp.get(i);
            List<AnswerDto> answersTemp = answerRepository.findAllByQuestion_QuestionId(temp.getQuestionId())
                    .stream()
                    .map(answer -> mapper.map(answer, AnswerDto.class))
                    .toList();
            temp.setAnswers(answersTemp);
        }
        return questionResp;

    }

    private String conductQuestionUploadUrl(String fileName) {
        return uploadBaseUrl.endsWith("/") ? uploadBaseUrl + uploadDir + fileName : uploadBaseUrl + "/" + uploadDir + fileName;
    }
}
