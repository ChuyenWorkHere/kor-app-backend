package com.korean.learningapp.services;

import com.korean.learningapp.enums.TrackType;
import com.korean.learningapp.payload.LessonDto;
import com.korean.learningapp.payload.ProgressDto;


import java.util.List;

public interface ProgressService {

    List<ProgressDto> getAllProgressByType(TrackType trackType, Long trackId);

    ProgressDto getProgressByTypeAndId(ProgressDto progressDto);

    ProgressDto updateUserProgress(ProgressDto progressDto);
}
