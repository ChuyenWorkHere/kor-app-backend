package com.korean.learningapp.entities;

import com.korean.learningapp.entities.common.DateAuditing;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "questions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Question extends DateAuditing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questionId;

    @Lob
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String questionText;

    private String questionMedia;

    @Lob
    private String questionHint;

    @Lob
    private String questionExplain;

    private Integer orderNo;

    @ManyToOne
    @JoinColumn(name = "content_id")
    private Content content;

}
