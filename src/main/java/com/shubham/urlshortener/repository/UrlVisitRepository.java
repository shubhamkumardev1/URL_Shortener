package com.shubham.urlshortener.repository;

import com.shubham.urlshortener.entity.UrlVisit;
import org.springframework.data.jpa.repository.JpaRepository;
import com.shubham.urlshortener.entity.Url;

import java.util.UUID;

public interface UrlVisitRepository
        extends JpaRepository<UrlVisit, UUID> {
    long countByUrl(Url url);
}