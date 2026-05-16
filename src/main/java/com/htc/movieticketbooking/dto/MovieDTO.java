package com.htc.movieticketbooking.dto;

import com.htc.movieticketbooking.enums.Genre;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MovieDTO {
	private int movieId;

    @NotBlank(message = "Movie title is required")
    private String title;

    @NotNull(message = "Genre is required")
    private Genre genre;

    @Min(value = 30, message = "Duration must be at least 30 minutes")
    private int duration;
}
