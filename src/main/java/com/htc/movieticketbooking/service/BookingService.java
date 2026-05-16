package com.htc.movieticketbooking.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import com.htc.movieticketbooking.dto.BookingDTO;
import com.htc.movieticketbooking.entity.Booking;
import com.htc.movieticketbooking.exception.BookingNotFoundException;
import com.htc.movieticketbooking.exception.SeatUnavailableException;
import com.htc.movieticketbooking.exception.ShowNotFoundException;
import com.htc.movieticketbooking.exception.UserNotFoundException;
import com.itextpdf.text.DocumentException;

public interface BookingService {
	 BookingDTO createBooking(int userId, int showId, List<String> seatno) throws UserNotFoundException, ShowNotFoundException, SeatUnavailableException, IOException, DocumentException ;
	    BookingDTO getBookingById(int bookingId) throws BookingNotFoundException;
	    List<Booking> getAllBookings();
	    BookingDTO cancelBooking(int bookingId) throws BookingNotFoundException;
}
