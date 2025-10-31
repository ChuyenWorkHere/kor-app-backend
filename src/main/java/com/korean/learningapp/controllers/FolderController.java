package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.FolderDto;
import com.korean.learningapp.payload.requests.SearchRequest;
import com.korean.learningapp.repositories.FolderService;
import com.korean.learningapp.utils.CustomResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class FolderController {

    private final FolderService folderService;

    @GetMapping("/users/me/folders")
    public ResponseEntity<?> getAllFolders(@ModelAttribute SearchRequest request) {
        List<FolderDto> responses = folderService.getAllFolders(request);

        return CustomResponse.success(HttpStatus.OK, responses);
    }

    @GetMapping("/users/me/folders/{folderId}")
    public ResponseEntity<?> getFolderDetail(@PathVariable("folderId") Long folderId) {
        FolderDto response = folderService.getFolderDetail(folderId);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/users/me/folders")
    public ResponseEntity<?> createOneFolder(@RequestBody FolderDto folderDto) {
        FolderDto response = folderService.createOneFolder(folderDto);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PutMapping("/users/me/folders/{folderId}")
    public ResponseEntity<?> updateFolder(@PathVariable("folderId") Long folderId,
                                             @RequestBody FolderDto folderDto) {
        FolderDto response = folderService.updateFolder(folderId, folderDto);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @DeleteMapping("/users/me/folders/{folderId}")
    public ResponseEntity<?> deleteFolder(@PathVariable("folderId") Long folderId) {
        String response = folderService.deleteFolder(folderId);

        return CustomResponse.success(HttpStatus.OK, response);
    }
}
