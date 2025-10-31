package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.Tag;
import com.korean.learningapp.payload.TagDto;
import com.korean.learningapp.repositories.TagRepository;
import com.korean.learningapp.services.TagService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagServiceImpl implements TagService {

    @Autowired
    private TagRepository tagRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public List<TagDto> getAllTags() {
        return tagRepository.findAll()
                .stream()
                .map(tag -> mapper.map(tag, TagDto.class))
                .toList();
    }

    @Override
    public TagDto saveTag(TagDto tagDto) {

        Tag newTag = new Tag();
        newTag.setTagName(tagDto.getTagName());

        newTag = tagRepository.save(newTag);

        return mapper.map(newTag, TagDto.class);
    }
}
