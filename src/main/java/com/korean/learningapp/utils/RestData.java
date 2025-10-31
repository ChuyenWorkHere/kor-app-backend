package com.korean.learningapp.utils;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;

@Getter@Setter
@NoArgsConstructor@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RestData<T> {

    private String status;
    private T data;
    private String message;

    //success and fail constructor
    public RestData(String status, T data) {
        this.status = status;
        this.data = data;
        message = null;
    }

    //error constructor
    public RestData(String status, String message) {
        this.status = status;
        this.data = null;
        this.message = message;
    }

    public static <T> RestData<T> success(T data) {
        return new RestData<>("success", data);
    }

    /**
     * Tạo phản hồi thành công với phân trang.
     * @param items Danh sách bản ghi
     * @param pagination Thông tin phân trang
     * @param <T> Kiểu dữ liệu của bản ghi
     * @return RestData với status "success" và PagedData
     */
    public static <T> RestData<PagedData<T>> success(List<T> items, Pagination pagination) {
        return new RestData<>("success", new PagedData<>(items, pagination));
    }

    public static <T> RestData<T> fail(T data) {
        return new RestData<>("fail", data);
    }

    public static <T> RestData<T> error(String message) {
        return new RestData<>("error", message);
    }


    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class PagedData<T> {
        private List<T> items;
        private Pagination pagination;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Pagination {

        private Integer currentPage;
        private Integer totalPages;
        private Integer totalItems;
        private Integer perPage;
        private boolean lastPage;
    }
}
