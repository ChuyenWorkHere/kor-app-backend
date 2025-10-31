package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.Deck;
import com.korean.learningapp.entities.Flashcard;
import com.korean.learningapp.entities.User;
import com.korean.learningapp.exceptions.ResourceNotFoundException;
import com.korean.learningapp.payload.DeckDto;
import com.korean.learningapp.payload.FlashcardDto;
import com.korean.learningapp.payload.requests.SearchRequest;
import com.korean.learningapp.repositories.DeckRepository;
import com.korean.learningapp.repositories.FlashcardRepository;
import com.korean.learningapp.services.DeckService;
import com.korean.learningapp.utils.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;


@Service
@RequiredArgsConstructor
public class DeckServiceImpl implements DeckService {

    private static final Logger logger = LoggerFactory.getLogger(DeckServiceImpl.class);

    private final DeckRepository deckRepository;

    private final FlashcardRepository flashcardRepository;

    private final ModelMapper mapper;

    private final AuthUtil authUtil;

    @Override
    public List<DeckDto> findAllByUser(SearchRequest request) {
        User loggedInUser = authUtil.getLoggedInUser();

        Pageable pageable = PageRequest.of(request.getPageNumber(), request.getPageSize());

        Page<Deck> deckPage = deckRepository.findAllByUser_UserId(loggedInUser.getUserId(), pageable);

        List<Deck> decks = deckPage.getContent();

        Map<Long, Long> deckWithTotalFlashcard = countListTotalFlashcard(decks);

        return decks
                .stream()
                .map(deck -> {
                    DeckDto temp = mapper.map(deck, DeckDto.class);
                    Long totalFlashcard = deckWithTotalFlashcard.get(temp.getId());
                    temp.setTotalFlashcard(totalFlashcard);
                    return temp;
                })
                .toList();
    }

    @Override
    public List<DeckDto> findAllByUser() {
        User loggedInUser = authUtil.getLoggedInUser();

        List<Deck> decks = deckRepository.findAllByUser_UserId(loggedInUser.getUserId());

        Map<Long, Long> deckWithTotalFlashcard = countListTotalFlashcard(decks);

        return decks
                .stream()
                .map(deck -> {
                    DeckDto temp = mapper.map(deck, DeckDto.class);
                    Long totalFlashcard = deckWithTotalFlashcard.get(temp.getId());
                    temp.setTotalFlashcard(totalFlashcard);
                    return temp;
                })
                .toList();
    }

    @Override
    public List<DeckDto> findPublicDecks(SearchRequest request) {

        Pageable pageable = PageRequest.of(request.getPageNumber(), request.getPageSize());

        Page<Deck> deckPage = deckRepository.findByHideFalse(pageable);

        List<Deck> decks = deckPage.getContent();

        Map<Long, Long> deckWithTotalFlashcard = countListTotalFlashcard(decks);

        return decks
                .stream()
                .map(deck -> {
                    DeckDto temp = mapper.map(deck, DeckDto.class);
                    Long totalFlashcard = deckWithTotalFlashcard.get(temp.getId());
                    temp.setTotalFlashcard(totalFlashcard);
                    return temp;
                })
                .toList();
    }

    @Override
    public DeckDto findDeckDetail(Long deckId) {

        User loggedInUser = authUtil.getLoggedInUser();

        Deck deck = deckRepository.findById(deckId)
                .orElseThrow(() -> new ResourceNotFoundException("Bộ thẻ không tồn tại"));

        if( !deck.getUser().getUserId().equals(loggedInUser.getUserId()) &&
                deck.isHide()) {
            throw new ResourceNotFoundException("Bộ thẻ không tồn tại");
        }

        List<Flashcard> flashcards = flashcardRepository.findAllByDeck_Id(deck.getId());

        List<FlashcardDto> flashcardDtos = flashcards.stream()
                .map(card -> mapper.map(card, FlashcardDto.class))
                .toList();

        DeckDto response = mapper.map(deck, DeckDto.class);
        response.setFlashcards(flashcardDtos);

        return response;
    }

    @Override
    public DeckDto createDeck(DeckDto deckDto) {

        User loggedInUser = authUtil.getLoggedInUser();

        Deck newDeck = Deck.builder()
                .name(deckDto.getName())
                .description(deckDto.getDescription())
                .hide(deckDto.isHide())
                .user(loggedInUser)
                .build();

        List<Flashcard> flashcards = deckDto.getFlashcards()
                .stream().map(cardDto -> {
                    Flashcard temp = mapper.map(cardDto, Flashcard.class);
                    temp.setId(null);
                    temp.setDeck(newDeck);
                    return temp;
                })
                .toList();

        newDeck.setFlashcards(flashcards);

        Deck savedDeck = deckRepository.save(newDeck);

        DeckDto resp = mapper.map(savedDeck, DeckDto.class);
        resp.setTotalFlashcard(countTotalFlashcard(savedDeck));
        return resp;
    }

    @Override
    @Transactional
    public DeckDto editDeck(Long deckId, DeckDto deckDto) {

        Deck deck = deckRepository.findById(deckId)
                .orElseThrow(() -> new ResourceNotFoundException("Bộ thẻ không tồn tại"));

        deck.setName(deckDto.getName());
        deck.setDescription(deckDto.getDescription());
        deck.setHide(deckDto.isHide());

        List<Flashcard> oldFlashcards = deck.getFlashcards();

        for (FlashcardDto cardDto : deckDto.getFlashcards()) {
            if (cardDto.getId() == null) {

                //Card mới
                Flashcard newCard = mapper.map(cardDto, Flashcard.class);
                newCard.setId(null);
                newCard.setDeck(deck);
                oldFlashcards.add(newCard);

            } else {

                //Card cũ
                Flashcard existing = oldFlashcards.stream()
                        .filter(c -> c.getId().equals(cardDto.getId()))
                        .findFirst()
                        .orElse(null);

                if (existing != null) {
                    existing.setWord(cardDto.getWord());
                    existing.setDefinition(cardDto.getDefinition());
                } else {
                    logger.warn("Ai đó đã truyền dữ liệu flashcard không đúng");
                }
            }
        }

        List<Long> newIds = deckDto.getFlashcards().stream()
                .map(FlashcardDto::getId)
                .filter(id -> id != null)
                .toList();

        oldFlashcards.removeIf(card -> !newIds.contains(card.getId()));

        deck.setFlashcards(oldFlashcards);

        Deck savedDeck = deckRepository.save(deck);
        DeckDto resp = mapper.map(savedDeck, DeckDto.class);
        resp.setTotalFlashcard(countTotalFlashcard(savedDeck));
        return resp;
    }

    @Override
    public String deleteDeck(Long deckId) {

        User loggedInUser = authUtil.getLoggedInUser();

        Optional<Deck> deckOptional = deckRepository.findByIdAndUser_UserId(deckId, loggedInUser.getUserId());

        if(deckOptional.isEmpty()){
            throw new ResourceNotFoundException("Không tìm thấy bộ từ vựng");
        } else {
            deckRepository.delete(deckOptional.get());
            logger.info("Bộ từ vựng có id = {} đã bị xóa", deckOptional.get().getId());
        }
        return "success";
    }

    private Map<Long, Long> countListTotalFlashcard(List<Deck> decks) {

        List<Long> deckIds = decks.stream()
                .map(Deck::getId)
                .toList();

        List<Object[]> data = flashcardRepository.countListTotalFlashcard(deckIds);

        Map<Long, Long> deckWithTotalFlashcard = new HashMap<>();

        for (Object[] row : data) {
            deckWithTotalFlashcard.put((Long) row[0], (Long) row[1]);
        }

        return deckWithTotalFlashcard;
    }

    private Long countTotalFlashcard(Deck deck) {
        return flashcardRepository.countTotalFlashcard(deck.getId());
    }
}
