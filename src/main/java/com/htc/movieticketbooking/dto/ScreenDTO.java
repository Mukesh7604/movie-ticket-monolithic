package com.htc.movieticketbooking.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ScreenDTO {
	private int screenId;

    @NotBlank(message = "Screen name is required")
    private String screenName;

    @Min(value = 1, message = "Total seats must be at least 1")
    private int totalSeats;

    @Min(value = 1, message = "Theater ID must be a positive integer")
    private int theaterId;
}
