package com.htc.movieticketbooking.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class TheaterDTO {
	private int theaterId;

    @NotBlank(message = "Theater name is required")
    @Size(min = 5, max = 15, message = "Theater name must be between 5 and 15 characters")
    private String theaterName;

    @NotBlank(message = "Location is required")
    @Size(min = 5, max = 15, message = "Location must be between 5 and 15 characters")
    private String location;

}
