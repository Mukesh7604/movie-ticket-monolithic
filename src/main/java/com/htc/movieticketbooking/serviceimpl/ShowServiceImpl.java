package com.htc.movieticketbooking.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.movieticketbooking.dto.ShowDTO;
import com.htc.movieticketbooking.entity.Movie;
import com.htc.movieticketbooking.entity.Screen;
import com.htc.movieticketbooking.entity.Show;
import com.htc.movieticketbooking.exception.MovieNotFoundException;
import com.htc.movieticketbooking.exception.ScreenNotFoundException;
import com.htc.movieticketbooking.exception.ShowNotFoundException;
import com.htc.movieticketbooking.repository.MovieRepository;
import com.htc.movieticketbooking.repository.ScreenRepository;
import com.htc.movieticketbooking.repository.SeatRepository;
import com.htc.movieticketbooking.repository.ShowRepository;
import com.htc.movieticketbooking.service.ShowService;
import com.htc.movieticketbooking.util.DtoConverter;

@Service
public class ShowServiceImpl implements ShowService {

    private ShowRepository showRepository;

    private ScreenRepository screenRepository;

    private MovieRepository movieRepository;

    private DtoConverter dtoConverter;
    
    private SeatRepository seatRepository;

   
    public ShowServiceImpl(ShowRepository showRepository, ScreenRepository screenRepository,
			MovieRepository movieRepository, DtoConverter dtoConverter,SeatRepository seatRepository) {
		super();
		this.showRepository = showRepository;
		this.screenRepository = screenRepository;
		this.movieRepository = movieRepository;
		this.dtoConverter = dtoConverter;
		this.seatRepository=seatRepository;
	}


	@Override
    public ShowDTO addShow(ShowDTO showDTO) throws ScreenNotFoundException, MovieNotFoundException {
        Screen screen = screenRepository.findById(showDTO.getScreenId())
                .orElseThrow(() -> new ScreenNotFoundException("Screen not found with ID: " + showDTO.getScreenId()));

        Movie movie = movieRepository.findById(showDTO.getMovieId())
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with ID: " + showDTO.getMovieId()));

//        Optional<Show> existingShow = showRepository.findByScreenAndShowTime(screen, showDTO.getShowTime());
//        if (existingShow.isPresent()) {
//            throw new RuntimeException("A show is already scheduled on this screen at this time.");
//        }
       
        Show show = new Show();
        show.setScreen(screen);
        show.setMovie(movie);
        show.setDate(showDTO.getDate());
        show.setShowTime(showDTO.getShowTime());
        show.setAvailableSeats(showDTO.getAvailableSeats());  
        show.setPrice(showDTO.getPrice());

        Show savedShow = showRepository.save(show);
        return dtoConverter.convertToDTO(savedShow, ShowDTO.class);
    }

  
    @Override
    public ShowDTO findShowById(int showId) throws ShowNotFoundException {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new ShowNotFoundException("Show not found with ID: " + showId));

        ShowDTO showDTO = dtoConverter.convertToDTO(show, ShowDTO.class);
        return showDTO;
    }

    @Override
    public List<ShowDTO> getAllShows() {
        List<Show> shows = showRepository.findAll();
        return dtoConverter.convertToDTOList(shows ,ShowDTO.class);
    }

    @Override
    public ShowDTO updateShow(ShowDTO showDTO) throws ShowNotFoundException {
        Show existingShow = showRepository.findById(showDTO.getShowId())
                .orElseThrow(() -> new ShowNotFoundException("Show not found with ID: " + showDTO.getShowId()));

        existingShow.setShowTime(showDTO.getShowTime());
        existingShow.setDate(showDTO.getDate());
        existingShow.setPrice(showDTO.getPrice());

        Show updatedShow = showRepository.save(existingShow);
        return dtoConverter.convertToDTO(updatedShow, ShowDTO.class);
    }

    @Override
    public boolean deleteShow(int showId) throws ShowNotFoundException {
        if (!showRepository.existsById(showId)) {
            throw new ShowNotFoundException("Show not found with ID: " + showId);
        }
        
        //seatRepository.deleteByShowId(showId);
        showRepository.deleteById(showId);
        return true;
    }

   }
