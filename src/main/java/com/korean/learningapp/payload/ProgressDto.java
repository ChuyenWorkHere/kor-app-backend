package com.korean.learningapp.payload;

import com.korean.learningapp.entities.User;
import com.korean.learningapp.enums.ProgressStatus;
import com.korean.learningapp.enums.TrackType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProgressDto {

    private Long progressId;

    @NotNull
    private TrackType trackType;

    @NotNull
    private Long trackId;

    @NotNull
    private ProgressStatus status;

    private Double percentage;

    //default progress
    public ProgressDto(TrackType trackType, Long trackId) {
        this.trackType = trackType;
        this.trackId = trackId;
        this.status = ProgressStatus.NOT_STARTED;
        this.percentage = 0d;
    }
}
