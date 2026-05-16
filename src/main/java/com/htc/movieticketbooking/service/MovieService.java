package com.htc.movieticketbooking.service;

import java.util.List;

import com.htc.movieticketbooking.dto.MovieDTO;
import com.htc.movieticketbooking.entity.Movie;
import com.htc.movieticketbooking.enums.Genre;
import com.htc.movieticketbooking.exception.MovieNotFoundException;

public interface MovieService {
	MovieDTO addMovie(MovieDTO movieDTO);
    MovieDTO findMovieById(int movieId) throws MovieNotFoundException;
    List<MovieDTO> getAllMovies();
    MovieDTO updateMovie(MovieDTO movieDTO) throws MovieNotFoundException;
    boolean deleteMovie(int movieId) throws MovieNotFoundException;
}
