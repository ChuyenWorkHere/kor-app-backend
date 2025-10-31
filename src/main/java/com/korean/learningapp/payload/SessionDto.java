package com.korean.learningapp.payload;

import com.korean.learningapp.entities.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionDto {

    private Long sessionId;

    private LocalDate date;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private LocalDateTime lastActiveTime;

    private Long durationMinutes;

}
