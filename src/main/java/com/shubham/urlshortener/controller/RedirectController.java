package com.shubham.urlshortener.controller;

import com.shubham.urlshortener.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@RestController
@RequiredArgsConstructor
public class RedirectController {

    private final UrlService urlService;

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