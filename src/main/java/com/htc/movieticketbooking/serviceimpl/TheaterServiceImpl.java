package com.htc.movieticketbooking.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.movieticketbooking.dto.TheaterDTO;
import com.htc.movieticketbooking.dto.UserDTO;
import com.htc.movieticketbooking.entity.Theater;
import com.htc.movieticketbooking.exception.TheaterNotFoundException;
import com.htc.movieticketbooking.repository.TheaterRepository;
import com.htc.movieticketbooking.service.TheaterService;
import com.htc.movieticketbooking.util.DtoConverter;

@Service
public class TheaterServiceImpl implements TheaterService {

	private TheaterRepository theaterRepository;
	private DtoConverter dtoConverter;
	
	
	
	public TheaterServiceImpl(TheaterRepository theaterRepository, DtoConverter dtoConverter) {
		super();
		this.theaterRepository = theaterRepository;
		this.dtoConverter = dtoConverter;
	}

	@Override
	public TheaterDTO addTheater(TheaterDTO theaterDTO) {
		
		Theater theater= dtoConverter.convertToEntity(theaterDTO, Theater.class);
		Theater saveTheater=theaterRepository.save(theater);
		return dtoConverter.convertToDTO(saveTheater, TheaterDTO.class);
	}

	@Override
	public List<TheaterDTO> findAllTheater() {
		List<Theater> theaterlist= theaterRepository.findAll();
		return dtoConverter.convertToDTOList(theaterlist, TheaterDTO.class);
	}

	@Override
	public TheaterDTO findByTheaterId(int theaterId) throws TheaterNotFoundException {
		
		Theater theater = theaterRepository.findById(theaterId)
                .orElseThrow(() -> new TheaterNotFoundException("Theater not found with ID: " + theaterId));
        return dtoConverter.convertToDTO(theater, TheaterDTO.class);
	}

	
	@Override
	public TheaterDTO updateTheater(TheaterDTO theaterDTO) throws TheaterNotFoundException {
		 Theater existingTheater = theaterRepository.findById(theaterDTO.getTheaterId())
	                .orElseThrow(() -> new TheaterNotFoundException("Theater not found with ID: " + theaterDTO.getTheaterId()));

	        existingTheater.setTheaterName(theaterDTO.getTheaterName());
	        existingTheater.setLocation(theaterDTO.getLocation());

	        Theater updatedTheater = theaterRepository.save(existingTheater);
	        return dtoConverter.convertToDTO(updatedTheater, TheaterDTO.class);
	}

	@Override
	public boolean removeTheater(int theaterId) throws TheaterNotFoundException {
		if (!theaterRepository.existsById(theaterId)) {
            throw new TheaterNotFoundException("Theater not found with ID: " + theaterId);
        }
        theaterRepository.deleteById(theaterId);
        return true;
	}

	
}
