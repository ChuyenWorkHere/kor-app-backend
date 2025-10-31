package com.korean.learningapp.repositories;

import com.korean.learningapp.entities.Deck;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeckRepository extends JpaRepository<Deck, Long> {

    Page<Deck> findAllByUser_UserId(Long userId, Pageable pageable);

    List<Deck> findAllByUser_UserId(Long userId);

    Page<Deck> findByHideFalse(Pageable pageable);

    Optional<Deck> findByIdAndUser_UserId(Long deckId, Long userId);

}
