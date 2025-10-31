package com.korean.learningapp.payload.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.korean.learningapp.payload.SessionDto;
import com.korean.learningapp.payload.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSessionResponse {

    private UserDto user;

    @JsonProperty("minutes")
    private Long monthlyDurationMins;

}
