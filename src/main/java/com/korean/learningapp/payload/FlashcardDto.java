package com.korean.learningapp.payload;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlashcardDto {

    private Long id;

    @NotBlank(message = "Thuật ngữ không được để trống")
    private String word;

    @NotBlank(message = "Định nghĩa không được để trống")
    private String definition;
}
