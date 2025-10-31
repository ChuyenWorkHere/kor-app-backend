package com.korean.learningapp.entities;

import com.korean.learningapp.entities.common.DateAuditing;
import com.korean.learningapp.enums.ProgressStatus;
import com.korean.learningapp.enums.TrackType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "progress")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Progress extends DateAuditing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long progressId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TrackType trackType;

    @Column(nullable = false)
    private Long trackId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 25)
    private ProgressStatus status;

    private Double percentage;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    //default progress
    public Progress(TrackType trackType, Long trackId) {
        this.trackType = trackType;
        this.trackId = trackId;
        this.status = ProgressStatus.NOT_STARTED;
        this.percentage = 0d;
    }

}
