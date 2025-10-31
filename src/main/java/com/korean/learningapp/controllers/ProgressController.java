package com.korean.learningapp.controllers;

import com.korean.learningapp.enums.TrackType;
import com.korean.learningapp.payload.CourseDto;
import com.korean.learningapp.payload.ProgressDto;
import com.korean.learningapp.services.ProgressService;
import com.korean.learningapp.utils.CustomResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProgressController {

    @Autowired
    private ProgressService progressService;

    @GetMapping("/users/me/progress")
    public ResponseEntity<?> getMyProgress(@RequestParam(name = "trackType", required = true) String trackType,
                                           @RequestParam(name = "trackId", required = true) Long trackId) {
        TrackType type = TrackType.valueOf(trackType.toUpperCase());
        List<ProgressDto> response = progressService.getAllProgressByType(type, trackId);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/users/me/progress")
    public ResponseEntity<?> updateMyProgress(@RequestBody ProgressDto progressDto) {
        ProgressDto response = progressService.updateUserProgress(progressDto);

        return CustomResponse.success(HttpStatus.OK, response);
    }

}
