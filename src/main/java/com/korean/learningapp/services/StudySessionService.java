package com.korean.learningapp.services;

import com.korean.learningapp.payload.SessionDto;
import com.korean.learningapp.payload.responses.UserSessionResponse;

import java.util.List;

public interface StudySessionService {

    SessionDto startOrResume();
    void ping(Long sessionId);
    Long getDailyDuration();
    Long getMonthlyDuration();
    List<UserSessionResponse> getTopDuration();
}
