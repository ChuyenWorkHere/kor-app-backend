package com.korean.learningapp.payload;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.korean.learningapp.enums.ContentLevel;
import com.korean.learningapp.enums.ContentType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContentDto {

    private Long contentId;

    @NotBlank(message = "Tên bài tập không được để trống")
    private String contentName;

    private String contentDesc;

    @NotNull(message = "Kiểu bài tập không hợp lệ")
    private ContentType contentType;

    @NotNull(message = "Độ khó của bài tập không hợp lệ")
    private ContentLevel contentLevel;

    private String contentTag;

    private String contentText;

    private Integer orderNo;

    private ProgressDto myProgress;

}
