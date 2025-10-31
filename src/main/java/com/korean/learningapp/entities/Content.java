package com.korean.learningapp.entities;

import com.korean.learningapp.entities.common.DateAuditing;
import com.korean.learningapp.enums.ContentLevel;
import com.korean.learningapp.enums.ContentType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Content extends DateAuditing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long contentId;

    private String contentName;

    private String contentDesc;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private ContentType contentType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private ContentLevel contentLevel;

    private String contentTag;

    @Lob
    private String contentText;

    private Integer orderNo;

    @ManyToOne
    @JoinColumn(name = "leson_id")
    private Lesson lesson;
}
