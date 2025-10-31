package com.korean.learningapp.entities;

import com.korean.learningapp.entities.common.DateAuditing;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "courses")
@Getter@Setter
@NoArgsConstructor@AllArgsConstructor
@Builder
public class Course extends DateAuditing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;

    private String courseName;

    private String courseSlug;

    private String imageUrl;

}
