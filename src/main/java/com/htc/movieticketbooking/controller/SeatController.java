package com.htc.movieticketbooking.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.htc.movieticketbooking.entity.Seat;
import com.htc.movieticketbooking.enums.SeatStatus;
import com.htc.movieticketbooking.exception.ScreenNotFoundException;
import com.htc.movieticketbooking.exception.SeatsAlreadyCreatedException;
import com.htc.movieticketbooking.exception.ShowNotFoundException;
import com.htc.movieticketbooking.serviceimpl.SeatServiceImpl;
import com.htc.movieticketbooking.util.ResponseStructure;

import java.util.List;

@RestController
@RequestMapping("/v3/ticketbooking/seat")
public class SeatController {

    private SeatServiceImpl seatServiceImpl;
    
    

    public SeatController(SeatServiceImpl seatServiceImpl) {
		super();
		this.seatServiceImpl = seatServiceImpl;
	}


	@GetMapping("/screen/{showdId}")
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ResponseStructure<Boolean>> getSeatsByScreen(@PathVariable int showdId) throws ShowNotFoundException, SeatsAlreadyCreatedException {
        boolean  seats = seatServiceImpl.createSeat(showdId);

        ResponseStructure<Boolean> response = new ResponseStructure<>();
        response.setData(seats);
        response.setMessage("Seats retrieved successfully!");
        response.setStatusCode(HttpStatus.OK.value());

		return ResponseEntity.status((seats ? HttpStatus.OK : HttpStatus.UNAUTHORIZED)).body(response);
    }


    @PutMapping("/{seatId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<Seat>> updateSeatStatus(@PathVariable int seatId, @RequestParam SeatStatus status) {
     Seat seat =	seatServiceImpl.updateSeatStatus(seatId, status);

        ResponseStructure<Seat> response = new ResponseStructure<>();
        response.setData(seat);
        response.setMessage("Seat is now " + status);
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }
}