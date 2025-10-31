package com.korean.learningapp.entities;

import com.korean.learningapp.entities.common.DateAuditing;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "answers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Answer extends DateAuditing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long answerId;

    @Lob
    private String answerText;

    @Column(name = "isCorrect")
    private Boolean correct;

    private Integer orderNo;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;

}
