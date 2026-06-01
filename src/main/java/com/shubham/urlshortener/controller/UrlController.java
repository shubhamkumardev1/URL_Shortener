package com.shubham.urlshortener.controller;

import com.shubham.urlshortener.dto.request.CreateShortUrlRequest;
import com.shubham.urlshortener.dto.response.ApiResponse;
import com.shubham.urlshortener.dto.response.ShortUrlResponse;
import com.shubham.urlshortener.dto.response.UrlStatisticsResponse;
import com.shubham.urlshortener.service.UrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@RestController
@RequestMapping("/api/urls")
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    @PostMapping
    public ResponseEntity<ApiResponse<ShortUrlResponse>>
    createShortUrl(
            @Valid
            @RequestBody
            CreateShortUrlRequest request
    ) {

        ShortUrlResponse response =
                urlService.createShortUrl(
                        request
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Short URL created successfully",
                                response
                        )
                );
    }
    @GetMapping("/{shortCode}/stats")
    public ResponseEntity<
            ApiResponse<UrlStatisticsResponse>>
    getStatistics(
            @PathVariable
            String shortCode
    ) {

        UrlStatisticsResponse response =
                urlService.getStatistics(
                        shortCode
                );

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "URL statistics fetched successfully",
                        response
                )
        );
    }
}