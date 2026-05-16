package com.htc.movieticketbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.htc.movieticketbooking.dto.ScreenDTO;
import com.htc.movieticketbooking.exception.ScreenNotFoundException;
import com.htc.movieticketbooking.exception.TheaterNotFoundException;
import com.htc.movieticketbooking.serviceimpl.ScreenServiceImpl;
import com.htc.movieticketbooking.util.ResponseStructure;

@RestController
@RequestMapping("/v3/ticketbooking/screen")
public class ScreenController {

    
    private ScreenServiceImpl screenServiceImpl;
    
    public ScreenController(ScreenServiceImpl screenServiceImpl) {
		super();
		this.screenServiceImpl = screenServiceImpl;
	}

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<ScreenDTO>> addScreen(@RequestBody ScreenDTO screenDTO) throws TheaterNotFoundException {
        ScreenDTO savedScreen = screenServiceImpl.addScreen(screenDTO);

        ResponseStructure<ScreenDTO> response = new ResponseStructure<>();
        response.setData(savedScreen);
        response.setMessage("Screen added successfully!");
        response.setStatusCode(HttpStatus.CREATED.value());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ResponseStructure<List<ScreenDTO>>> getAllScreens() {
        List<ScreenDTO> screens = screenServiceImpl.getAllScreens();

        ResponseStructure<List<ScreenDTO>> response = new ResponseStructure<>();
        response.setData(screens);
        response.setMessage("All screens retrieved successfully!");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{screenId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<ScreenDTO>> findScreenById(@PathVariable int screenId) throws ScreenNotFoundException {
        ScreenDTO screen = screenServiceImpl.findScreenById(screenId);

        ResponseStructure<ScreenDTO> response = new ResponseStructure<>();
        response.setData(screen);
        response.setMessage("Screen found successfully!");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<ScreenDTO>> updateScreen(@RequestBody ScreenDTO screenDTO) throws ScreenNotFoundException {
        ScreenDTO updatedScreen = screenServiceImpl.updateScreen(screenDTO);

        ResponseStructure<ScreenDTO> response = new ResponseStructure<>();
        response.setData(updatedScreen);
        response.setMessage("Screen updated successfully!");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{screenId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseStructure<String>> deleteScreen(@PathVariable int screenId) throws ScreenNotFoundException {
        screenServiceImpl.deleteScreen(screenId);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setData("Screen deleted successfully!");
        response.setMessage("Screen has been removed.");
        response.setStatusCode(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }
}