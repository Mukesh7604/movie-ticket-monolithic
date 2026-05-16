package com.htc.movieticketbooking.service;

import java.util.List;

import com.htc.movieticketbooking.entity.Seat;
import com.htc.movieticketbooking.enums.SeatStatus;
import com.htc.movieticketbooking.exception.ScreenNotFoundException;
import com.htc.movieticketbooking.exception.SeatsAlreadyCreatedException;
import com.htc.movieticketbooking.exception.ShowNotFoundException;

public interface SeatsService {
	
	boolean createSeat(int screenId) throws ScreenNotFoundException, ShowNotFoundException, SeatsAlreadyCreatedException;
	    //List<Seat> getSeatsByScreen(int screenId) throws ScreenNotFoundException;
	   // List<Seat> getAvailableSeatsByShow(int showId);
	    Seat updateSeatStatus(int seatId, SeatStatus status);
	
}
