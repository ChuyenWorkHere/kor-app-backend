package com.korean.learningapp.payload;


import com.korean.learningapp.entities.Course;
import com.korean.learningapp.entities.Level;
import com.korean.learningapp.entities.Tag;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LessonDto {

    private Long lessonId;

    @NotBlank(message = "Tên bài học không thể để trống")
    private String lessonTitle;

    private String lessonThumbnail;

    @Size(max = 1000, message = "Mô tả không được vượt quá 1000 ký tự")
    private String lessonDesc;

    @Positive(message = "Thời lượng yêu cầu phải lớn hơn 0")
    private Integer requiredMinute;

    private String lessonSlug;

    @NotNull(message = "Bài học phải thuộc một khóa học")
    private CourseDto course;

    @NotNull(message = "Bài học phải có cấp độ")
    private LevelDto level;

    private List<TagDto> tags;

    private List<ContentDto> contents;

    private ProgressDto myProgress;

}
