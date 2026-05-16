package com.htc.movieticketbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.htc.movieticketbooking.entity.Movie;
import com.htc.movieticketbooking.enums.Genre;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
	
	List<Movie> findByTitleContainingIgnoreCase(String title);

    List<Movie> findByGenre(Genre genre);

    List<Movie> findByDurationLessThanEqual(int duration);

    List<Movie> findByTitleAndGenre(String title, Genre genre);
}
