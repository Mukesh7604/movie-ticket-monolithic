package com.htc.movieticketbooking.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.htc.movieticketbooking.dto.BookingDTO;
import com.htc.movieticketbooking.entity.Booking;
import com.htc.movieticketbooking.exception.SeatUnavailableException;
import com.htc.movieticketbooking.exception.ShowNotFoundException;
import com.htc.movieticketbooking.exception.UserNotFoundException;
import com.htc.movieticketbooking.serviceimpl.BookingServiceImpl;
import com.htc.movieticketbooking.util.ResponseStructure;
import com.itextpdf.text.DocumentException;

@RestController
@RequestMapping("/v3/ticketbookingapp/booking")
public class BookingController {
	
	private  BookingServiceImpl bookingServiceImpl;
	
	 public BookingController(BookingServiceImpl bookingServiceImpl) {
		super();
		this.bookingServiceImpl = bookingServiceImpl;
	}

	@PostMapping("/user/{userId}/show/{showId}")
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	    public ResponseEntity<ResponseStructure<BookingDTO>> createBooking(
	            @PathVariable("userId") int userId, @PathVariable("showId") int showId, @RequestBody List<String> seatno) throws UserNotFoundException, ShowNotFoundException, SeatUnavailableException, IOException, DocumentException {

	        BookingDTO booking = bookingServiceImpl.createBooking(userId, showId, seatno);

	        ResponseStructure<BookingDTO> response = new ResponseStructure<>();
	        response.setData(booking);
	        response.setMessage("Booking created successfully");
	        response.setStatusCode(HttpStatus.CREATED.value());

	        return ResponseEntity.status(HttpStatus.CREATED).body(response);
	    }
	 @GetMapping
		@PreAuthorize("hasRole('ADMIN')")

	    public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings() {
	        List<Booking> bookings = bookingServiceImpl.getAllBookings();

	        ResponseStructure<List<Booking>> response = new ResponseStructure<>();
	        response.setData(bookings);
	        response.setMessage("All bookings retrieved successfully!");
	        response.setStatusCode(HttpStatus.OK.value());

	        return ResponseEntity.ok(response);
	    }

}
