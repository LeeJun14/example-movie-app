package com.example.movieapp.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class GetMovieResponse {
    private Long  id;
    private String title;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

    public GetMovieResponse(Long id, String title, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.createdAt = createdAt;
        this.modifiedAt = updatedAt;
    }
}
