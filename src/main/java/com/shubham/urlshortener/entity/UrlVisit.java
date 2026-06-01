package com.shubham.urlshortener.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "url_visits")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UrlVisit {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "url_id",
            nullable = false
    )
    private Url url;

    @Column(nullable = false)
    private LocalDateTime visitedAt;
}