package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.StudySession;
import com.korean.learningapp.repositories.StudySessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SessionCleanupService {

    @Autowired
    private StudySessionRepository sessionRepository;

    private static final Integer TIMEOUT_SEC = 10 * 60;

    @Scheduled(cron = "0 */10 * * * ?")
    @Transactional
    public void cleanUpActiveSessions() {
        List<StudySession> activeSessions = sessionRepository.findAllByEndTimeIsNull();

        LocalDateTime now = LocalDateTime.now();
        for(StudySession ss: activeSessions) {
            if(Duration.between(ss.getLastActiveTime(), now).getSeconds() > TIMEOUT_SEC) {
                ss.setEndTime(ss.getLastActiveTime());

                long durationMin = Duration.between(ss.getStartTime(), ss.getEndTime()).toMinutes();
                ss.setDurationMinutes(durationMin);
                sessionRepository.save(ss);
            }
        }
    }
}
