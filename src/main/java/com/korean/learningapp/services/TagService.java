package com.korean.learningapp.services;

import com.korean.learningapp.payload.TagDto;

import java.util.List;

public interface TagService {

    List<TagDto> getAllTags();

    TagDto saveTag(TagDto tagDto);



}
