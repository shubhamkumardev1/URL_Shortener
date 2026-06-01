package com.shubham.urlshortener.dto.response;

import java.util.UUID;

public record ShortUrlResponse(

        UUID id,
        String originalUrl,
        String shortCode,
        String shortUrl

) {
}