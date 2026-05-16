package com.htc.movieticketbooking.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.htc.movieticketbooking.dto.MovieDTO;
import com.htc.movieticketbooking.exception.MovieNotFoundException;
import com.htc.movieticketbooking.service.MovieService;
import com.htc.movieticketbooking.serviceimpl.MovieServiceImpl;
import com.htc.movieticketbooking.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

@RestController
@RequestMapping("/v3/ticketbookingapp/movie")
@CrossOrigin(origins = "http://localhost:5173/")
public class MovieController {

    
    private MovieServiceImpl movieServiceImpl;

    public MovieController(MovieServiceImpl movieServiceImpl) {
		super();
		this.movieServiceImpl = movieServiceImpl;
	}

    
	@PostMapping
	  @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<MovieDTO>> addMovie(@RequestBody MovieDTO movieDTO) {
        MovieDTO savedMovie = movieServiceImpl.addMovie(movieDTO);

        ResponseStructure<MovieDTO> response = new ResponseStructure<>();
        response.setData(savedMovie);
        response.setMessage("Movie added successfully!");
        response.setStatusCode(HttpStatus.CREATED.value());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ResponseStructure<List<MovieDTO>>> getAllMovies() {
        List<MovieDTO> movies = movieServiceImpl.getAllMovies();

        ResponseStructure<List<MovieDTO>> response = new ResponseStructure<>();
        response.setData(movies);
        response.setMessage("All movies retrieved successfully!");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{movieId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ResponseStructure<MovieDTO>> findMovieById(@PathVariable int movieId) throws MovieNotFoundException {
        MovieDTO movie = movieServiceImpl.findMovieById(movieId);

        ResponseStructure<MovieDTO> response = new ResponseStructure<>();
        response.setData(movie);
        response.setMessage("Movie found successfully!");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<MovieDTO>> updateMovie(@RequestBody MovieDTO movieDTO) throws MovieNotFoundException {
        MovieDTO updatedMovie = movieServiceImpl.updateMovie(movieDTO);

        ResponseStructure<MovieDTO> response = new ResponseStructure<>();
        response.setData(updatedMovie);
        response.setMessage("Movie updated successfully!");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{movieId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<String>> deleteMovie(@PathVariable int movieId) throws MovieNotFoundException {
    	movieServiceImpl.deleteMovie(movieId);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setData("Movie deleted successfully!");
        response.setMessage("Movie has been removed.");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }
}