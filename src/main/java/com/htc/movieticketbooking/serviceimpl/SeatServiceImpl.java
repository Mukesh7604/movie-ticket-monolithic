package com.htc.movieticketbooking.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.movieticketbooking.dto.ScreenDTO;
import com.htc.movieticketbooking.dto.ShowDTO;
import com.htc.movieticketbooking.entity.Screen;
import com.htc.movieticketbooking.entity.Seat;
import com.htc.movieticketbooking.entity.Show;
import com.htc.movieticketbooking.enums.SeatStatus;
import com.htc.movieticketbooking.exception.ScreenNotFoundException;
import com.htc.movieticketbooking.exception.SeatsAlreadyCreatedException;
import com.htc.movieticketbooking.exception.ShowNotFoundException;
import com.htc.movieticketbooking.repository.ScreenRepository;
import com.htc.movieticketbooking.repository.SeatRepository;
import com.htc.movieticketbooking.repository.ShowRepository;
import com.htc.movieticketbooking.service.SeatsService;
import com.htc.movieticketbooking.util.DtoConverter;

@Service
public class SeatServiceImpl implements SeatsService {

    private SeatRepository seatRepository;

    private ScreenRepository screenRepository;

    private ScreenServiceImpl screenServiceImpl;
    
    @Autowired
    private ShowRepository showRepository;
   
    private DtoConverter dtoConverter;
   

    public SeatServiceImpl(SeatRepository seatRepository, ScreenRepository screenRepository,
			ScreenServiceImpl screenServiceImpl, DtoConverter dtoConverter) {
		super();
		this.seatRepository = seatRepository;
		this.screenRepository = screenRepository;
		this.screenServiceImpl = screenServiceImpl;
		this.dtoConverter = dtoConverter;
	}

	@Override
	public boolean createSeat(int showId) throws ShowNotFoundException, SeatsAlreadyCreatedException  {	
	    Show show = showRepository.findById(showId)
	            .orElseThrow(() -> new ShowNotFoundException("Show not found with ID: " + showId));

	
	    List<Seat> existingSeats = seatRepository.findByShow(show);
	    if (!existingSeats.isEmpty()) {
	        
	       throw new SeatsAlreadyCreatedException("seats Already created");
	    }
	    for (int i = 1; i <= show.getAvailableSeats(); i++) {
	        Seat seat = new Seat();
	        seat.setShow(show);
	        seat.setSeatNumber("S" + i);
	        seat.setSeatStatus(SeatStatus.FREE);
	        seatRepository.save(seat);
	    }
	    return true;
	}
	@Override
	public Seat updateSeatStatus(int seatId, SeatStatus status) {
		 Seat seat = seatRepository.findById(seatId)
	                .orElseThrow(() -> new RuntimeException("Seat not found with ID: " + seatId));
	        seat.setSeatStatus(status);
	       seatRepository.save(seat);
		return seat;
		
	}
	

}
