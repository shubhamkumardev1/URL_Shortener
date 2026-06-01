package com.shubham.urlshortener.repository;

import com.shubham.urlshortener.entity.UrlVisit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UrlVisitRepository
        extends JpaRepository<UrlVisit, UUID> {
}