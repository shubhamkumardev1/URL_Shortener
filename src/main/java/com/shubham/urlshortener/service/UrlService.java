package com.shubham.urlshortener.service;

import com.shubham.urlshortener.dto.request.CreateShortUrlRequest;
import com.shubham.urlshortener.dto.response.ShortUrlResponse;
import com.shubham.urlshortener.dto.response.UrlStatisticsResponse;

public interface UrlService {

    ShortUrlResponse createShortUrl(
            CreateShortUrlRequest request
    );
    String getOriginalUrl(
            String shortCode
    );
    UrlStatisticsResponse getStatistics(
            String shortCode
    );
}