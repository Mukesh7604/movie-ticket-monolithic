package com.htc.movieticketbooking.service;

import java.util.List;
import java.util.Optional;

import com.htc.movieticketbooking.dto.ShowDTO;
import com.htc.movieticketbooking.entity.Show;
import com.htc.movieticketbooking.exception.MovieNotFoundException;
import com.htc.movieticketbooking.exception.ScreenNotFoundException;
import com.htc.movieticketbooking.exception.ShowNotFoundException;

public interface ShowService {
	ShowDTO addShow(ShowDTO showDTO) throws ScreenNotFoundException, MovieNotFoundException;
    ShowDTO findShowById(int showId) throws ShowNotFoundException;
    List<ShowDTO> getAllShows();
    ShowDTO updateShow(ShowDTO showDTO) throws ShowNotFoundException;
    boolean deleteShow(int showId) throws ShowNotFoundException;
}
