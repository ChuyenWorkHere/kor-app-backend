package com.korean.learningapp.payload;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.korean.learningapp.entities.Content;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long questionId;

    @NotNull
    @NotBlank
    private String questionText;

    private String questionMedia;

    private String questionHint;

    private String questionExplain;

    @NotNull
    private Integer orderNo;

    private ContentDto content;

    @NotNull
    private List<AnswerDto> answers = new ArrayList<>();

}
