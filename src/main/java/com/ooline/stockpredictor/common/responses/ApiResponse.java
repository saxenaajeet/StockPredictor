package com.ooline.stockpredictor.common.responses;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;   


@Setter
@Getter
@NoArgsConstructor
public class ApiResponse<T> {

    private String message;
    private boolean success;
    private T data;

    public ApiResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    public ApiResponse(String message, boolean success, T data) {
        this.message = message;
        this.success = success;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("Success", true, data);
    }

    public static <T> ApiResponse<T> failure(String message) {
        return new ApiResponse<>(message, false, null);
    }
}