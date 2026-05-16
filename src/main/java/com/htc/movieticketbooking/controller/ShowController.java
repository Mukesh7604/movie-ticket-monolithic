package com.htc.movieticketbooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.htc.movieticketbooking.dto.ShowDTO;
import com.htc.movieticketbooking.exception.MovieNotFoundException;
import com.htc.movieticketbooking.exception.ScreenNotFoundException;
import com.htc.movieticketbooking.exception.ShowNotFoundException;
import com.htc.movieticketbooking.service.ShowService;
import com.htc.movieticketbooking.serviceimpl.ShowServiceImpl;
import com.htc.movieticketbooking.util.ResponseStructure;

import java.util.List;

@RestController
@RequestMapping("/v3/ticketbooking/show")
public class ShowController {

    
    private ShowServiceImpl showServiceImpl;
    public ShowController(ShowServiceImpl showServiceImpl) {
		super();
		this.showServiceImpl = showServiceImpl;
	}

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<ShowDTO>> addShow(@RequestBody ShowDTO showDTO) throws ScreenNotFoundException, MovieNotFoundException {
        ShowDTO savedShow = showServiceImpl.addShow(showDTO);

        ResponseStructure<ShowDTO> response = new ResponseStructure<>();
        response.setData(savedShow);
        response.setMessage("Show added successfully!");
        response.setStatusCode(HttpStatus.CREATED.value());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{showId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ResponseStructure<ShowDTO>> findShowById(@PathVariable int showId) throws ShowNotFoundException {
        ShowDTO show = showServiceImpl.findShowById(showId);

        ResponseStructure<ShowDTO> response = new ResponseStructure<>();
        response.setData(show);
        response.setMessage("Show found successfully!");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ResponseStructure<List<ShowDTO>>> getAllShows() {
        List<ShowDTO> shows = showServiceImpl.getAllShows();

        ResponseStructure<List<ShowDTO>> response = new ResponseStructure<>();
        response.setData(shows);
        response.setMessage("All shows retrieved successfully!");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<ShowDTO>> updateShow(@RequestBody ShowDTO showDTO) throws ShowNotFoundException {
        ShowDTO updatedShow = showServiceImpl.updateShow(showDTO);

        ResponseStructure<ShowDTO> response = new ResponseStructure<>();
        response.setData(updatedShow);
        response.setMessage("Show updated successfully!");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{showId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<String>> deleteShow(@PathVariable int showId) throws ShowNotFoundException {
    	showServiceImpl.deleteShow(showId);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setData("Show deleted successfully!");
        response.setMessage("Show has been removed.");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }
}