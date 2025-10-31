package com.korean.learningapp.services.impl;

import com.korean.learningapp.services.FileService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {

    @Value("${project.uploads}")
    private String baseUploadPath;

    @Override
    public String uploadFile(String dir, MultipartFile file) throws IOException {

        String originalName = file.getOriginalFilename();

        String randomId = UUID.randomUUID().toString();
        String fileName = randomId.concat(originalName.substring(originalName.lastIndexOf(".")));
        String filePath = baseUploadPath + dir + fileName;

        //Folder
        String path = baseUploadPath + dir;

        File folder = new File(path);
        if(!folder.exists()) {
            folder.mkdir();
        }

        Files.copy(file.getInputStream(), Paths.get(filePath));
        return fileName;
    }
}
