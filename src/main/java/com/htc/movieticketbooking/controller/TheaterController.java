package com.htc.movieticketbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.htc.movieticketbooking.dto.TheaterDTO;
import com.htc.movieticketbooking.exception.TheaterNotFoundException;
import com.htc.movieticketbooking.serviceimpl.TheaterServiceImpl;
import com.htc.movieticketbooking.util.ResponseStructure;


@RestController
@RequestMapping("/v3/ticketbookingapp/theater")
@CrossOrigin(origins = "http://localhost:5173/")
public class TheaterController {

    
    private TheaterServiceImpl theaterServiceImpl;

    
    
    public TheaterController(TheaterServiceImpl theaterServiceImpl) {
		super();
		this.theaterServiceImpl = theaterServiceImpl;
	}

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<TheaterDTO>> addTheater(@RequestBody TheaterDTO theaterDTO) {
    	
        TheaterDTO savedTheater = theaterServiceImpl.addTheater(theaterDTO);

        ResponseStructure<TheaterDTO> response = new ResponseStructure<>();
        response.setData(savedTheater);
        response.setMessage("Theater added successfully!");
        response.setStatusCode(HttpStatus.CREATED.value());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ResponseStructure<List<TheaterDTO>>> findAllTheater()
    {
    	List<TheaterDTO> theater= theaterServiceImpl.findAllTheater();
    	
    	ResponseStructure<List<TheaterDTO>> response=new ResponseStructure<>();
    	response.setData(theater);
    	response.setMessage("List of Theater");
    	response.setStatusCode(HttpStatus.OK.value());
    	
		return ResponseEntity.ok(response);
    }
    
    @GetMapping("/theaterId/{theaterId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ResponseStructure<TheaterDTO>> findTheater(@RequestBody int theaterId) throws TheaterNotFoundException
    {
    	TheaterDTO theaterDTO= theaterServiceImpl.findByTheaterId(theaterId);
        ResponseStructure<TheaterDTO> response = new ResponseStructure<>();
        response.setData(theaterDTO);
        response.setMessage("Theater Found succesfully");
        response.setStatusCode(HttpStatus.OK.value());

		return ResponseEntity.ok(response);
    	
    }
    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<TheaterDTO>> updateTheater(@RequestBody TheaterDTO theaterDTO) throws TheaterNotFoundException {
        TheaterDTO updatedTheater = theaterServiceImpl.updateTheater(theaterDTO);

        ResponseStructure<TheaterDTO> response = new ResponseStructure<>();
        response.setData(updatedTheater);
        response.setMessage("Theater updated successfully!");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{theaterId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<String>> deleteTheater(@PathVariable int theaterId) throws TheaterNotFoundException {
        theaterServiceImpl.removeTheater(theaterId);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setData("Theater deleted successfully!");
        response.setMessage("Theater has been removed.");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }
}
