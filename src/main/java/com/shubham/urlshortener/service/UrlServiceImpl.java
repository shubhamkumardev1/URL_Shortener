package com.shubham.urlshortener.service;

import com.shubham.urlshortener.dto.request.CreateShortUrlRequest;
import com.shubham.urlshortener.dto.response.ShortUrlResponse;
import com.shubham.urlshortener.entity.Url;
import com.shubham.urlshortener.exception.AliasAlreadyExistsException;
import com.shubham.urlshortener.exception.ResourceNotFoundException;
import com.shubham.urlshortener.repository.UrlRepository;
import com.shubham.urlshortener.util.ShortCodeGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.shubham.urlshortener.entity.UrlVisit;
import com.shubham.urlshortener.repository.UrlVisitRepository;
import com.shubham.urlshortener.dto.response.UrlStatisticsResponse;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UrlServiceImpl
        implements UrlService {

    private final UrlRepository urlRepository;
    private final UrlVisitRepository urlVisitRepository;

    @Override
    public ShortUrlResponse createShortUrl(
            CreateShortUrlRequest request
    ) {

        String shortCode;

        if (request.customAlias() != null
                && !request.customAlias().isBlank()) {

            if (urlRepository.existsByCustomAlias(
                    request.customAlias()
            )) {

                throw new AliasAlreadyExistsException(
                        "Alias already exists"
                );
            }

            shortCode =
                    request.customAlias();

        } else {

            do {

                shortCode =
                        ShortCodeGenerator.generate();

            } while (
                    urlRepository.existsByShortCode(
                            shortCode
                    )
            );
        }

        Url url =
                Url.builder()
                        .originalUrl(
                                request.originalUrl()
                        )
                        .shortCode(
                                shortCode
                        )
                        .customAlias(
                                request.customAlias()
                        )
                        .createdAt(
                                LocalDateTime.now()
                        )
                        .build();

        Url savedUrl =
                urlRepository.save(url);

        return new ShortUrlResponse(
                savedUrl.getId(),
                savedUrl.getOriginalUrl(),
                savedUrl.getShortCode(),
                "http://localhost:8080/s/"
                        + savedUrl.getShortCode()
        );
    }
    @Override
    public String getOriginalUrl(
            String shortCode
    ) {

        Url url =
                urlRepository
                        .findByShortCode(shortCode)
                        .orElseThrow(
                                () ->
                                        new ResourceNotFoundException(
                                                "Short URL not found"
                                        )
                        );

        UrlVisit visit =
                UrlVisit.builder()
                        .url(url)
                        .visitedAt(
                                LocalDateTime.now()
                        )
                        .build();

        urlVisitRepository.save(
                visit
        );

        return url.getOriginalUrl();
    }
    @Override
    public UrlStatisticsResponse getStatistics(
            String shortCode
    ) {

        Url url =
                urlRepository
                        .findByShortCode(shortCode)
                        .orElseThrow(
                                () ->
                                        new ResourceNotFoundException(
                                                "Short URL not found"
                                        )
                        );

        long totalClicks =
                urlVisitRepository.countByUrl(
                        url
                );

        return new UrlStatisticsResponse(
                url.getOriginalUrl(),
                url.getShortCode(),
                totalClicks,
                url.getCreatedAt()
        );
    }
}