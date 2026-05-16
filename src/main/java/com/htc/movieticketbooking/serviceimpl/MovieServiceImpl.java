package com.htc.movieticketbooking.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.movieticketbooking.dto.MovieDTO;
import com.htc.movieticketbooking.entity.Movie;
import com.htc.movieticketbooking.enums.Genre;
import com.htc.movieticketbooking.exception.MovieNotFoundException;
import com.htc.movieticketbooking.repository.MovieRepository;
import com.htc.movieticketbooking.service.MovieService;
import com.htc.movieticketbooking.util.DtoConverter;

@Service
public class MovieServiceImpl implements MovieService {

	private MovieRepository movieRepository;

	private DtoConverter dtoConverter;

	public MovieServiceImpl(MovieRepository movieRepository, DtoConverter dtoConverter) {
		super();
		this.movieRepository = movieRepository;
		this.dtoConverter = dtoConverter;
	}

	@Override
	public MovieDTO addMovie(MovieDTO movieDTO) {
		Movie movie = dtoConverter.convertToEntity(movieDTO, Movie.class);

		Movie savedMovie = movieRepository.save(movie);

		return dtoConverter.convertToDTO(savedMovie, MovieDTO.class);

	}

	@Override
	public MovieDTO findMovieById(int movieId) throws MovieNotFoundException {
		Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with ID: " + movieId));
        return dtoConverter.convertToDTO(movie, MovieDTO.class);
	}

	@Override
	public List<MovieDTO> getAllMovies() {
		List<Movie> movies = movieRepository.findAll();
		return dtoConverter.convertToDTOList(movies, MovieDTO.class);
	}

	@Override
	public MovieDTO updateMovie(MovieDTO movieDTO) throws MovieNotFoundException {
		Movie existingMovie = movieRepository.findById(movieDTO.getMovieId())
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with ID: " + movieDTO.getMovieId()));

        existingMovie.setTitle(movieDTO.getTitle());
        existingMovie.setGenre(movieDTO.getGenre());
        existingMovie.setDuration(movieDTO.getDuration());

        Movie updatedMovie = movieRepository.save(existingMovie);
        return dtoConverter.convertToDTO(updatedMovie, MovieDTO.class);
	}

	@Override
	public boolean deleteMovie(int movieId) throws MovieNotFoundException {
		if (!movieRepository.existsById(movieId)) {
            throw new MovieNotFoundException("Movie not found with ID: " + movieId);
        }
        movieRepository.deleteById(movieId);
        return true;
	}

}
