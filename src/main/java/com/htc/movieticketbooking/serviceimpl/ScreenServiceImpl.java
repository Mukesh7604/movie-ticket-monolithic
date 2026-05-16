package com.htc.movieticketbooking.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.weaving.DefaultContextLoadTimeWeaver;
import org.springframework.stereotype.Service;

import com.htc.movieticketbooking.dto.ScreenDTO;
import com.htc.movieticketbooking.entity.Screen;
import com.htc.movieticketbooking.entity.Theater;
import com.htc.movieticketbooking.exception.ScreenNotFoundException;
import com.htc.movieticketbooking.exception.TheaterNotFoundException;
import com.htc.movieticketbooking.repository.ScreenRepository;
import com.htc.movieticketbooking.repository.TheaterRepository;
import com.htc.movieticketbooking.service.ScreenService;
import com.htc.movieticketbooking.util.DtoConverter;

@Service
public class ScreenServiceImpl implements ScreenService{
	
      private   ScreenRepository screenRepository;

	    private TheaterRepository theaterRepository; 

	    private DtoConverter dtoConverter;
	
	public ScreenServiceImpl(ScreenRepository screenRepository, TheaterRepository theaterRepository,
				DtoConverter dtoConverter) {
			super();
			this.screenRepository = screenRepository;
			this.theaterRepository = theaterRepository;
			this.dtoConverter = dtoConverter;
		}

	@Override
	public ScreenDTO addScreen(ScreenDTO screenDTO) throws TheaterNotFoundException {
		Theater theater=theaterRepository.findById(screenDTO.getTheaterId())
				.orElseThrow(() -> new TheaterNotFoundException("Theater not found with ID: " + screenDTO.getTheaterId()));
		
		Screen screen=new Screen();
		screen.setScreenName(screenDTO.getScreenName());
		screen.setTotalSeats(screenDTO.getTotalSeats());
		screen.setTheater(theater);
		Screen savedScreen=screenRepository.save(screen);
		
		return dtoConverter.convertToDTO(savedScreen, ScreenDTO.class);
	}

	@Override
	public ScreenDTO findScreenById(int screenId) throws ScreenNotFoundException {
		 Screen screen = screenRepository.findById(screenId)
	                .orElseThrow(() -> new ScreenNotFoundException("Screen not found with ID: " + screenId));
	        return dtoConverter.convertToDTO(screen, ScreenDTO.class);
	}

	@Override
	public List<ScreenDTO> getAllScreens() {
		List<Screen> screens = screenRepository.findAll();
		return dtoConverter.convertToDTOList(screens, ScreenDTO.class);
	}

	@Override
	public ScreenDTO updateScreen(ScreenDTO screenDTO) throws ScreenNotFoundException {
		Screen existingScreen = screenRepository.findById(screenDTO.getScreenId())
                .orElseThrow(() -> new ScreenNotFoundException("Screen not found with ID: " + screenDTO.getScreenId()));

        existingScreen.setScreenName(screenDTO.getScreenName());
        existingScreen.setTotalSeats(screenDTO.getTotalSeats());
        
        Screen updatedScreen = screenRepository.save(existingScreen);
        return dtoConverter.convertToDTO(updatedScreen, ScreenDTO.class);
	}

	@Override
	public boolean deleteScreen(int screenId) throws ScreenNotFoundException {
		 if (!screenRepository.existsById(screenId)) {
	            throw new ScreenNotFoundException("Screen not found with ID: " + screenId);
	        }
	        screenRepository.deleteById(screenId);
	        return true;
	}

    
}
