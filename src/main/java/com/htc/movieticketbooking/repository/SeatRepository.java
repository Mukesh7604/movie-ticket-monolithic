package com.htc.movieticketbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.htc.movieticketbooking.entity.Screen;
import com.htc.movieticketbooking.entity.Seat;
import com.htc.movieticketbooking.entity.Show;
import com.htc.movieticketbooking.enums.SeatStatus;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Integer> {

	List<Seat> findByShow(Show show);
    
	//void deleteByShowId(int showId);
	Seat findBySeatNumberAndShow_ShowId(String seatNumber, int showId);


}
