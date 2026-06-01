package com.shubham.urlshortener.controller;

import com.shubham.urlshortener.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequiredArgsConstructor
public class RedirectController {

    private final UrlService urlService;

    @Operation(
            summary = "Redirect to original URL",
            description = "Redirects user from short URL to original URL"
    )
    @GetMapping("/s/{shortCode}")
    public RedirectView redirect(
            @PathVariable
            String shortCode
    ) {

        String originalUrl =
                urlService.getOriginalUrl(
                        shortCode
                );

        return new RedirectView(
                originalUrl
        );
    }
}