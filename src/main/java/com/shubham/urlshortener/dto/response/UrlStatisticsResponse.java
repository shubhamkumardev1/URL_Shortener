package com.shubham.urlshortener.dto.response;

import java.time.LocalDateTime;

public record UrlStatisticsResponse(

        String originalUrl,
        String shortCode,
        Long totalClicks,
        LocalDateTime createdAt

) {
}