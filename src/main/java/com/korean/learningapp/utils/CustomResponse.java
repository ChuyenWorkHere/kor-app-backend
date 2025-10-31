package com.korean.learningapp.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;


public class CustomResponse {

    public static ResponseEntity<?> success() {
        return ResponseEntity.ok().build();
    }

    public static ResponseEntity<RestData<?>> success(HttpStatus httpStatus, Object data) {
        RestData<?> response = RestData.success(data);
        return new ResponseEntity(response, httpStatus);
    }

    public static ResponseEntity<RestData<?>> success(HttpStatus httpStatus, List<Object> items, RestData.Pagination pagination) {
        RestData<?> response = RestData.success(items, pagination);
        return new ResponseEntity(response, httpStatus);
    }

    public static ResponseEntity<RestData<?>> fail(HttpStatus httpStatus, Object data) {
        RestData<?> response = RestData.fail(data);
        return new ResponseEntity(response, httpStatus);
    }

    public static ResponseEntity<RestData<?>> error(HttpStatus httpStatus, String message) {
        RestData<?> response = RestData.error(message);
        return new ResponseEntity(response, httpStatus);
    }
}
