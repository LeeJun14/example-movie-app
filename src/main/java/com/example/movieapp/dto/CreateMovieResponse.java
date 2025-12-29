package com.example.movieapp.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class CreateMovieResponse {
    private final Long movieId;
    private final String title;
    private final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;

    public CreateMovieResponse(Long movieId, String title,  LocalDateTime createdAt, LocalDateTime modifiedAt) {
        this.movieId = movieId;
        this.title = title;
        this.createdAt = LocalDateTime.now();
        this.modifiedAt = LocalDateTime.now();
    }
}
