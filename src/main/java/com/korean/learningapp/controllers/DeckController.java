package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.DeckDto;
import com.korean.learningapp.payload.requests.SearchRequest;
import com.korean.learningapp.services.DeckService;
import com.korean.learningapp.utils.CustomResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class DeckController {

    private final DeckService deckService;

    @GetMapping("/users/me/decks")
    public ResponseEntity<?> getAllDeckByUser(@ModelAttribute SearchRequest request) {
        List<DeckDto> responses = deckService.findAllByUser(request);

        return CustomResponse.success(HttpStatus.OK, responses);
    }

    @GetMapping("/users/me/decks/all")
    public ResponseEntity<?> getAllDeckByUser() {
        List<DeckDto> responses = deckService.findAllByUser();

        return CustomResponse.success(HttpStatus.OK, responses);
    }

    @GetMapping("/users/decks/public")
    public ResponseEntity<?> getAllPublicDeck(@ModelAttribute SearchRequest request) {
        List<DeckDto> responses = deckService.findPublicDecks(request);

        return CustomResponse.success(HttpStatus.OK, responses);
    }

    @GetMapping("/users/decks/{deckId}")
    public ResponseEntity<?> getDeckDetail(@PathVariable("deckId") Long deckId) {

        DeckDto response = deckService.findDeckDetail(deckId);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/users/me/decks")
    public ResponseEntity<?> createOneDeck(@Valid @RequestBody DeckDto deckDto) {
        DeckDto response = deckService.createDeck(deckDto);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PutMapping("/users/me/decks/{deckId}")
    public ResponseEntity<?> editDeck(@Valid @RequestBody DeckDto deckDto,
                                      @PathVariable(name = "deckId") Long deckId) {
        DeckDto response = deckService.editDeck(deckId, deckDto);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @DeleteMapping("/users/me/decks/{deckId}")
    public ResponseEntity<?> deleteDeck(@PathVariable(name = "deckId") Long deckId) {
        String response = deckService.deleteDeck(deckId);

        return CustomResponse.success(HttpStatus.OK, response);
    }
}
