package com.shubham.urlshortener.dto.request;

import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record CreateShortUrlRequest(

        @URL(message = "Invalid URL format")
        String originalUrl,

        @Size(
                min = 3,
                max = 30,
                message = "Alias must be between 3 and 30 characters"
        )
        String customAlias

) {
}