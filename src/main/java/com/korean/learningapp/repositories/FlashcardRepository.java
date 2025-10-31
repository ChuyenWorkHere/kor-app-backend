package com.korean.learningapp.repositories;

import com.korean.learningapp.entities.Flashcard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlashcardRepository extends JpaRepository<Flashcard, Long> {

    List<Flashcard> findAllByDeck_Id(Long deckId);

    @Query("SELECT f.deck.id, COUNT(f) " +
            "FROM Flashcard f " +
            "WHERE f.deck.id IN :deckIds " +
            "GROUP BY f.deck.id ")
    List<Object[]> countListTotalFlashcard(List<Long> deckIds);

    @Query("SELECT COUNT(f) " +
            "FROM Flashcard f " +
            "WHERE f.deck.id = :deckId ")
    Long countTotalFlashcard(Long deckId);
}
