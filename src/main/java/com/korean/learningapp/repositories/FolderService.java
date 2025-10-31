package com.korean.learningapp.repositories;

import com.korean.learningapp.payload.FolderDto;
import com.korean.learningapp.payload.requests.SearchRequest;

import java.util.List;

public interface FolderService {

    FolderDto createOneFolder(FolderDto folderDto);

    List<FolderDto> getAllFolders(SearchRequest request);

    FolderDto getFolderDetail(Long folderId);

    FolderDto updateFolder(Long folderId, FolderDto folderDto);

    String deleteFolder(Long folderId);
}
