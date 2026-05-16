package com.htc.movieticketbooking.service;

import java.util.List;
import java.util.Optional;

import com.htc.movieticketbooking.dto.TheaterDTO;
import com.htc.movieticketbooking.entity.Theater;
import com.htc.movieticketbooking.exception.TheaterNotFoundException;

public interface TheaterService {
	TheaterDTO addTheater(TheaterDTO theaterDTO);

	List<TheaterDTO> findAllTheater();

	TheaterDTO findByTheaterId(int theaterId) throws TheaterNotFoundException;

	TheaterDTO updateTheater(TheaterDTO theaterDTO) throws TheaterNotFoundException;

	boolean removeTheater(int theaterId) throws TheaterNotFoundException;

}
