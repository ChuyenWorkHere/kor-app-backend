package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.LevelDto;
import com.korean.learningapp.payload.TagDto;
import com.korean.learningapp.services.LevelService;
import com.korean.learningapp.services.TagService;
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
@RequestMapping("/api/v1")
public class TagController {

    @Autowired
    private TagService tagService;

    @GetMapping("/public/tags")
    public ResponseEntity<?> getAllLevels() {
        List<TagDto> response = tagService.getAllTags();

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/admin/tags")
    public ResponseEntity<?> addLevel(@RequestBody  TagDto tagDto) throws IOException {
        TagDto response = tagService.saveTag(tagDto);

        return CustomResponse.success(HttpStatus.OK, response);
    }

}
