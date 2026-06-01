package com.shubham.urlshortener.dto.response;

public record ApiResponse<T>(

        boolean success,
        String message,
        T data

) {
}