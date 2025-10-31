package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.LevelDto;
import com.korean.learningapp.services.LevelService;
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
public class LevelController {

    @Autowired
    private LevelService levelService;

    @GetMapping("/public/levels")
    public ResponseEntity<?> getAllLevels() {
        List<LevelDto> response = levelService.getAllLevels();

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/admin/levels")
    public ResponseEntity<?> addLevel(@Valid @RequestPart(name = "level")LevelDto levelDto
            , @RequestPart(name = "levelImg")MultipartFile file) throws IOException {
        LevelDto response = levelService.saveLevel(levelDto, file);

        return CustomResponse.success(HttpStatus.OK, response);
    }



}
