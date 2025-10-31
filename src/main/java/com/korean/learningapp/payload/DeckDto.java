package com.korean.learningapp.payload;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeckDto {

    private Long id;

    @NotBlank(message = "Tên bộ thẻ không được để trống")
    private String name;

    @NotBlank(message = "Mô tả không được để trống")
    private String description;

    private boolean hide;

    private Long totalFlashcard;

    private List<FlashcardDto> flashcards;

    private UserDto user;
}
