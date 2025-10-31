package com.korean.learningapp.services.impl;

import com.github.slugify.Slugify;
import com.korean.learningapp.entities.Content;
import com.korean.learningapp.entities.Lesson;
import com.korean.learningapp.entities.Progress;
import com.korean.learningapp.entities.User;
import com.korean.learningapp.enums.TrackType;
import com.korean.learningapp.exceptions.ResourceNotFoundException;
import com.korean.learningapp.payload.ContentDto;
import com.korean.learningapp.payload.ProgressDto;
import com.korean.learningapp.repositories.ContentRepository;
import com.korean.learningapp.repositories.LessonRepository;
import com.korean.learningapp.repositories.ProgressRepository;
import com.korean.learningapp.services.ContentService;
import com.korean.learningapp.services.FileService;
import com.korean.learningapp.services.ProgressService;
import com.korean.learningapp.utils.AuthUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContentServiceImpl implements ContentService {

    @Autowired
    private ContentRepository contentRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private ProgressRepository progressRepository;

    @Autowired
    private AuthUtil authUtil;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private FileService fileService;

    private final String uploadDir = "media/";

    @Value("${upload.base.url}")
    private String uploadBaseUrl;

    @Override
    public List<ContentDto> getAllContentsByLesson(String lessonSlug) {

        User loggedInUser = authUtil.getLoggedInUser();

        return contentRepository.findAllContentByLessonSlug(lessonSlug)
                .stream()
                .map(content -> {
                    ContentDto tempContent = modelMapper.map(content, ContentDto.class);

                    Progress contentProgress = progressRepository.findUserProgressByType(TrackType.CONTENT, tempContent.getContentId(), loggedInUser.getUserId())
                            .orElse(new Progress(TrackType.CONTENT, tempContent.getContentId()));

                    tempContent.setMyProgress(modelMapper.map(contentProgress, ProgressDto.class));

                    return tempContent;
                })
                .toList();
    }

    @Override
    public ContentDto saveContent(String lessonSlug, ContentDto contentDto) {

        Lesson lesson = lessonRepository.findLessonByLessonSlug(lessonSlug)
                .orElseThrow(() -> new ResourceNotFoundException("Không tồn tại bài học"));

        Content content = Content.builder()
                .contentName(contentDto.getContentName())
                .contentDesc(contentDto.getContentDesc())
                .contentLevel(contentDto.getContentLevel())
                .contentType(contentDto.getContentType())
                .contentTag(contentDto.getContentTag())
                .orderNo(contentDto.getOrderNo())
                .lesson(lesson)
                .build();

        content = contentRepository.save(content);
        return modelMapper.map(content, ContentDto.class);
    }

    @Override
    public List<ContentDto> saveAllContents(List<ContentDto> contentDtos) {
        return List.of();
    }
}
