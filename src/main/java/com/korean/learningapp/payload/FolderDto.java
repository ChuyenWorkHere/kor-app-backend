package com.korean.learningapp.payload;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FolderDto {

    private Long id;

    private String name;

    private List<DeckDto> decks;

    private Integer totalDecks;

}
