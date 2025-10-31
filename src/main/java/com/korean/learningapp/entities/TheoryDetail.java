package com.korean.learningapp.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "theory_detail")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TheoryDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long theoryDetailId;

    @Lob
    private String theoryContent;

    @OneToOne
    @JoinColumn(name = "content_id")
    private Content content;
}
