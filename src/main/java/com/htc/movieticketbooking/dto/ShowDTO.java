package com.htc.movieticketbooking.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ShowDTO {
	 private int showId;

	    @Min(value = 1, message = "Screen ID must be a positive integer")
	    private int screenId;

	    @Min(value = 1, message = "Movie ID must be a positive integer")
	    private int movieId;

	    @NotNull(message = "Date is required")
	    @FutureOrPresent(message = "Show date must be in the present or future")
	    private LocalDate date;

	    @NotNull(message = "Show time is required")
	    @JsonFormat(pattern = "HH:mm:ss")
	    private LocalTime showTime;

	    @Min(value = 1, message = "Available seats must be at least 1")
	    private int availableSeats;

	    @Min(value = 0, message = "Price cannot be negative")
	    private double price;
}
