package com.korean.learningapp.payload.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchRequest {

    private static Integer PAGE_NUMBER = 0;
    private static Integer PAGE_SIZE = 12;

    private Integer pageNumber = Integer.valueOf(SearchRequest.PAGE_NUMBER);
    private Integer pageSize= Integer.valueOf(SearchRequest.PAGE_SIZE);

}
