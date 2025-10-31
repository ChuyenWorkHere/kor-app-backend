package com.korean.learningapp.payload;

import com.korean.learningapp.entities.Question;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnswerDto {

    private Long answerId;

    @NotNull
    @NotBlank
    private String answerText;

    @NotNull
    @NotBlank
    private Boolean correct;

    @NotNull
    @NotBlank
    private Integer orderNo;

}
