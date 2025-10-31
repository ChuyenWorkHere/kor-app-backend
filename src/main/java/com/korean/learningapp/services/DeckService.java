package com.korean.learningapp.services;

import com.korean.learningapp.payload.DeckDto;
import com.korean.learningapp.payload.requests.SearchRequest;

import java.util.List;

public interface DeckService {

    List<DeckDto> findAllByUser(SearchRequest request);

    List<DeckDto> findAllByUser();

    List<DeckDto> findPublicDecks(SearchRequest searchRequest);

    DeckDto findDeckDetail(Long deckId);

    DeckDto createDeck(DeckDto deckDto);

    DeckDto editDeck(Long deckId, DeckDto deckDto);

    String deleteDeck(Long deckId);

}
