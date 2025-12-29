package com.example.movieapp.dto;

import lombok.Getter;

@Getter
public class UpdateMovieResponse {
    private Long  id;

    public UpdateMovieResponse(Long id){
        this.id = id;
    }
}
