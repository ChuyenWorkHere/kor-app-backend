package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.SessionDto;
import com.korean.learningapp.payload.responses.UserSessionResponse;
import com.korean.learningapp.services.StudySessionService;
import com.korean.learningapp.utils.CustomResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class StudySessionController {

    @Autowired
    private StudySessionService sessionService;

    @GetMapping("/users/session/start-or-resume")
    public ResponseEntity<?> startOrResumeSession() {
        SessionDto response = sessionService.startOrResume();

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/users/session/ping/{sessionId}")
    public ResponseEntity<?> ping(@PathVariable Long sessionId) {
        sessionService.ping(sessionId);
        return CustomResponse.success();
    }

    @GetMapping("/users/session/daily")
    public ResponseEntity<?> getDailyDuration() {
        Long response = sessionService.getDailyDuration();

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @GetMapping("/users/session/monthly")
    public ResponseEntity<?> getMonthlyDuration() {
        Long response = sessionService.getMonthlyDuration();

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @GetMapping("/public/session/ranking")
    public ResponseEntity<?> getTopDuration() {
        List<UserSessionResponse> responses = sessionService.getTopDuration();

        return CustomResponse.success(HttpStatus.OK, responses);
    }

}
