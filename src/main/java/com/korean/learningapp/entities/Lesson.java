package com.korean.learningapp.entities;

import com.korean.learningapp.entities.common.DateAuditing;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lessons")
@Getter@Setter
@NoArgsConstructor@AllArgsConstructor
@Builder
public class Lesson extends DateAuditing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long lessonId;

    private String lessonTitle;

    private String lessonThumbnail;

    private String lessonDesc;

    private Integer requiredMinute;

    private String lessonSlug;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "level_id")
    private Level level;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable( name = "lesson_tag",
            joinColumns = @JoinColumn(name = "lesson_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private List<Tag> tags;


}
