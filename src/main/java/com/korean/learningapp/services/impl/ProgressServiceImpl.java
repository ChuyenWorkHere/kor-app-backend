package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.Progress;
import com.korean.learningapp.entities.User;
import com.korean.learningapp.enums.TrackType;
import com.korean.learningapp.payload.ProgressDto;
import com.korean.learningapp.payload.UserDto;
import com.korean.learningapp.repositories.ProgressRepository;
import com.korean.learningapp.services.AuthService;
import com.korean.learningapp.services.ProgressService;
import com.korean.learningapp.utils.AuthUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProgressServiceImpl implements ProgressService {

    @Autowired
    private ProgressRepository progressRepository;

    @Autowired
    private AuthUtil authUtil;

    @Autowired
    private ModelMapper mapper;

    @Override
    public List<ProgressDto> getAllProgressByType(TrackType trackType, Long trackId) {

        User loggedInUser = authUtil.getLoggedInUser();


        return new ArrayList<>();
    }

    @Override
    public ProgressDto getProgressByTypeAndId(ProgressDto progressDto) {
        return null;
    }

    @Override
    public ProgressDto updateUserProgress(ProgressDto progressDto) {
        User loggedInUser = authUtil.getLoggedInUser();
        Optional<Progress> progressOptional = progressRepository.findUserProgressByType(progressDto.getTrackType(), progressDto.getTrackId(), loggedInUser.getUserId());

        ProgressDto progressResp = new ProgressDto();

        if(progressOptional.isPresent()) {
            Progress progress = progressOptional.get();
            progress.setStatus(progressDto.getStatus());
            progress.setPercentage(progressDto.getPercentage());
            Progress savedProgress = progressRepository.save(progress);
            progressResp = mapper.map(progress, ProgressDto.class);
        } else {
            Progress newProgress = new Progress(progressDto.getTrackType(), progressDto.getTrackId());
            newProgress.setPercentage(progressDto.getPercentage());
            newProgress.setStatus(progressDto.getStatus());
            newProgress.setUser(loggedInUser);
            newProgress = progressRepository.save(newProgress);
            progressResp = mapper.map(newProgress, ProgressDto.class);
        }

        return progressResp;
    }
}
