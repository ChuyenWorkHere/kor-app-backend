package com.korean.learningapp.services;

import com.korean.learningapp.payload.ContentDto;

import java.util.List;

public interface ContentService {

    List<ContentDto> getAllContentsByLesson(String lessonSlug);

    ContentDto saveContent(String lessonSlug, ContentDto contentDto);

    List<ContentDto> saveAllContents(List<ContentDto> contentDtos);
}
