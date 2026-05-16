package com.htc.movieticketbooking.service;

import java.util.List;
import java.util.Optional;

import com.htc.movieticketbooking.dto.ScreenDTO;
import com.htc.movieticketbooking.entity.Screen;
import com.htc.movieticketbooking.exception.ScreenNotFoundException;
import com.htc.movieticketbooking.exception.TheaterNotFoundException;

public interface ScreenService {
	 ScreenDTO addScreen(ScreenDTO screenDTO) throws TheaterNotFoundException;
	    ScreenDTO findScreenById(int screenId) throws ScreenNotFoundException;
	    List<ScreenDTO> getAllScreens();
	    ScreenDTO updateScreen(ScreenDTO screenDTO) throws ScreenNotFoundException;
	    boolean deleteScreen(int screenId) throws ScreenNotFoundException;
}
