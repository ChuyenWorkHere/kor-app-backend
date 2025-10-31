package com.korean.learningapp.services;

import com.korean.learningapp.payload.LevelDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface LevelService {

    List<LevelDto> getAllLevels();

    LevelDto saveLevel(LevelDto newLevel, MultipartFile file) throws IOException;
}
