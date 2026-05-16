package com.htc.movieticketbooking.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.htc.movieticketbooking.enums.BookingStatus;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingDTO {
	 private int bookingId;

	    @Min(value = 1, message = "User ID must be a positive integer")
	    private int userId;

	    @Min(value = 1, message = "Show ID must be a positive integer")
	    private int showId;

	    @NotNull(message = "Booking status is required")
	    private BookingStatus status;

	    @NotNull(message = "Seat numbers cannot be null")
	    private List<String> seatNumbers;  
    
	    private LocalDateTime bookingDateTime;

	    private double totalAmount;
}
