package com.korean.learningapp.payload;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor@AllArgsConstructor
public class CourseDto {

    private Long courseId;

    @NotBlank
    private String courseName;

    private String courseSlug;

    private String imageUrl;

}
