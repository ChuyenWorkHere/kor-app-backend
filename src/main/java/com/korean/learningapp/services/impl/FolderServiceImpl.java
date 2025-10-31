package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.Deck;
import com.korean.learningapp.entities.Folder;
import com.korean.learningapp.entities.User;
import com.korean.learningapp.exceptions.BadRequestException;
import com.korean.learningapp.exceptions.ResourceNotFoundException;
import com.korean.learningapp.payload.DeckDto;
import com.korean.learningapp.payload.FolderDto;
import com.korean.learningapp.payload.requests.SearchRequest;
import com.korean.learningapp.repositories.DeckRepository;
import com.korean.learningapp.repositories.FolderRepository;
import com.korean.learningapp.repositories.FolderService;
import com.korean.learningapp.utils.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FolderServiceImpl implements FolderService {

    private final FolderRepository folderRepository;
    private final DeckRepository deckRepository;
    private final ModelMapper modelMapper;
    private final AuthUtil authUtil;

    @Override
    public FolderDto createOneFolder(FolderDto folderDto) {

        User loggedInUser = authUtil.getLoggedInUser();

        Folder folder = new Folder();
        folder.setName(folderDto.getName());
        folder.setUser(loggedInUser);

        List<Long> deckIds = folderDto.getDecks()
                .stream().map(DeckDto::getId)
                .toList();
        List<Deck> decks = deckRepository.findAllById(deckIds);
        folder.setDecks(decks);

        Folder savedFolder = folderRepository.save(folder);
        FolderDto returnedFolder = modelMapper.map(savedFolder, FolderDto.class);
        returnedFolder.setTotalDecks(returnedFolder.getDecks().size());

        return returnedFolder;
    }

    @Override
    public List<FolderDto> getAllFolders(SearchRequest request) {
        User loggedInUser = authUtil.getLoggedInUser();

        Pageable pageable = PageRequest.of(request.getPageNumber(), request.getPageSize());

        Page<Folder> folderPage = folderRepository.findAllByUser_UserId(loggedInUser.getUserId(), pageable);

        return folderPage.getContent().stream()
                .map(folder -> {
                    FolderDto temp = modelMapper.map(folder, FolderDto.class);
                    temp.setTotalDecks(folder.getDecks().size());
                    return temp;
                })
                .toList();
    }

    @Override
    public FolderDto getFolderDetail(Long folderId) {

        User loggedInUser = authUtil.getLoggedInUser();

        Folder folder = folderRepository.findByIdAndUser_UserId(folderId, loggedInUser.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(("Không tìm thấy folder")));

        return modelMapper.map(folder, FolderDto.class);
    }

    @Override
    @Transactional
    public FolderDto updateFolder(Long folderId, FolderDto folderDto) {

        User loggedInUser = authUtil.getLoggedInUser();

        Folder folder = folderRepository.findByIdAndUser_UserId(folderId, loggedInUser.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(("Không tìm thấy folder")));

        List<Deck> oldDecks = folder.getDecks();
        List<Long> oldIds = oldDecks.stream().map(Deck::getId).toList();

        List<DeckDto> newDeckDtos = folderDto.getDecks();
        List<Long> newIds = newDeckDtos.stream().map(DeckDto::getId).toList();

        List<Deck> newDecks = deckRepository.findAllById(newIds);

        if(newDecks.size() == 0 ){
            throw new BadRequestException("Không tìm thấy bộ từ vựng");
        }

        for(Deck deck : newDecks) {
            if(!oldIds.contains(deck.getId())) {
                oldDecks.add(deck);
            }
        }

        for (Deck deck : new ArrayList<>(oldDecks)) {
            if(!newIds.contains(deck.getId())) {
                oldDecks.removeIf(d -> d.getId() == deck.getId());
                deck.getFolders().removeIf(f -> f.getId() == folderId);
            }
        }

        folder.setDecks(oldDecks);
        folder.setName(folderDto.getName());

        Folder savedFolder = folderRepository.save(folder);
        FolderDto returnedFolder = modelMapper.map(savedFolder, FolderDto.class);
        returnedFolder.setTotalDecks(returnedFolder.getDecks().size());

        return returnedFolder;
    }

    @Override
    public String deleteFolder(Long folderId) {
        User loggedInUser = authUtil.getLoggedInUser();

        Folder folder = folderRepository.findByIdAndUser_UserId(folderId, loggedInUser.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(("Không tìm thấy folder")));

        List<Deck> decks = folder.getDecks();
        decks.forEach(deck -> deck.getFolders().removeIf(f -> f.getId() == folderId));

        folderRepository.delete(folder);

        return "success";
    }

}
