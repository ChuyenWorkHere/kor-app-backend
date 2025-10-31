package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.StudySession;
import com.korean.learningapp.entities.User;
import com.korean.learningapp.exceptions.BadRequestException;
import com.korean.learningapp.exceptions.ResourceNotFoundException;
import com.korean.learningapp.payload.SessionDto;
import com.korean.learningapp.payload.UserDto;
import com.korean.learningapp.payload.responses.UserSessionResponse;
import com.korean.learningapp.repositories.StudySessionRepository;
import com.korean.learningapp.services.StudySessionService;
import com.korean.learningapp.utils.AuthUtil;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudySessionServiceImpl implements StudySessionService {

    public static Logger logger = LoggerFactory.getLogger(StudySessionServiceImpl.class);

    @Autowired
    private StudySessionRepository sessionRepository;

    private static final Integer TIMEOUT_SEC = 10 * 60;

    @Autowired
    private AuthUtil authUtil;

    @Autowired
    private ModelMapper mapper;

    @Override
    @Transactional
    public SessionDto startOrResume() {

        User loggedInUser = authUtil.getLoggedInUser();
        logger.info("Create or resume session with userId = {}", loggedInUser.getUserId());
        Optional<StudySession> activeSession = sessionRepository.findByUser_UserIdAndEndTimeIsNull(loggedInUser.getUserId());
        StudySession session;
        if(activeSession.isPresent()) {

            LocalDateTime now = LocalDateTime.now();
            session = activeSession.get();

            //Session timeout
            if(Duration.between(session.getLastActiveTime(), now).getSeconds() > TIMEOUT_SEC) {
                //End session cũ
                endSession(session);
                //Tạo session mới
                StudySession newSession = createNewSession(loggedInUser);
                return mapper.map(newSession, SessionDto.class);
            } else {
                return mapper.map(session, SessionDto.class);
            }
        } else {
            StudySession newSession = createNewSession(loggedInUser);
            return mapper.map(newSession, SessionDto.class);
        }
    }

    @Override
    public void ping(Long sessionId) {
        User loggedInUser = authUtil.getLoggedInUser();
        LocalDateTime now = LocalDateTime.now();
        StudySession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Session không tồn tại"));

        if(session.getUser().getUserId() != loggedInUser.getUserId()
                || session.getEndTime() != null) {
            throw new BadRequestException("Session đã kết thúc hoặc không tồn tại");
        }
        if(Duration.between(session.getLastActiveTime(), now).getSeconds() > TIMEOUT_SEC) {
            throw new BadRequestException("Session đã kết thúc");
        }

        session.setLastActiveTime(LocalDateTime.now());
        logger.info("User {} ping...", loggedInUser.getUserId());
        sessionRepository.save(session);
    }

    @Override
    public Long getDailyDuration() {
        User loggedInUser = authUtil.getLoggedInUser();

        Long userDailyMins = sessionRepository.findUserDailyDuration(loggedInUser.getUserId());

        return userDailyMins;
    }

    @Override
    public Long getMonthlyDuration() {
        User loggedInUser = authUtil.getLoggedInUser();

        Long userMonthlyMins = sessionRepository.findUserMonthlyDuration(loggedInUser.getUserId());

        return userMonthlyMins;
    }

    @Override
    public List<UserSessionResponse> getTopDuration() {
        Pageable pageable = PageRequest.of(0, 10);
        List<Object[]> usersWithDuration = sessionRepository.findTopDuration(pageable);

        return usersWithDuration.stream()
                .map(row -> {
                    UserSessionResponse userSession = new UserSessionResponse();
                    User user = (User) row[0];
                    Long duration = (Long) row[1];
                    userSession.setUser(mapper.map(user, UserDto.class));
                    userSession.setMonthlyDurationMins(duration);
                    return userSession;
                })
                .toList();
    }

    private StudySession createNewSession(User user) {
        StudySession newSession = new StudySession();
        newSession.setUser(user);
        newSession.setDate(LocalDate.now());
        newSession.setStartTime(LocalDateTime.now());
        newSession.setLastActiveTime(LocalDateTime.now());
        newSession.setDurationMinutes(0L);

        return sessionRepository.save(newSession);
    }

    private void endSession (StudySession studySession) {
        studySession.setEndTime(studySession.getLastActiveTime());

        long durationMin = Duration.between(studySession.getStartTime(), studySession.getEndTime()).toMinutes();
        studySession.setDurationMinutes(durationMin);

        sessionRepository.save(studySession);
    }
}
