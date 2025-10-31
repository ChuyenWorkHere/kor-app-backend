package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.Level;
import com.korean.learningapp.payload.LevelDto;
import com.korean.learningapp.repositories.LevelRepository;
import com.korean.learningapp.services.FileService;
import com.korean.learningapp.services.LevelService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@Transactional
public class LevelServiceImpl implements LevelService {

    @Autowired
    private LevelRepository levelRepository;

    @Autowired
    private FileService fileService;

    @Autowired
    private ModelMapper mapper;

    private final String levelImgUploadDir = "level/";

    @Value("${upload.base.url}")
    private String uploadBaseUrl;

    @Override
    public List<LevelDto> getAllLevels() {
        return levelRepository.findAll()
                .stream()
                .map(level -> {
                    LevelDto temp = mapper.map(level, LevelDto.class);
                    temp.setLevelImg(conductCourseImgUrl(temp.getLevelImg()));
                    return temp;
                } )
                .toList();
    }

    @Override
    public LevelDto saveLevel(LevelDto newLevel, MultipartFile file) throws IOException {

        String imageName = fileService.uploadFile(levelImgUploadDir, file);

        Level savedLevel = Level.builder()
                .levelName(newLevel.getLevelName())
                .levelDesc(newLevel.getLevelDesc())
                .levelImg(imageName)
                .build();

        savedLevel = levelRepository.save(savedLevel);

        return mapper.map(savedLevel, LevelDto.class);
    }

    private String conductCourseImgUrl(String imageName) {
        return uploadBaseUrl.endsWith("/") ? uploadBaseUrl + levelImgUploadDir + imageName : uploadBaseUrl + "/" + levelImgUploadDir + imageName;
    }
}
