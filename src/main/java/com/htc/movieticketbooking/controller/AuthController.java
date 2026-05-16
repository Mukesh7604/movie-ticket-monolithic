package com.htc.movieticketbooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.htc.movieticketbooking.dto.LoginRequest;
import com.htc.movieticketbooking.security.JwtService;
import com.htc.movieticketbooking.util.ResponseStructure;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/v1/ticketbooking/auth")
@Slf4j
@CrossOrigin(origins = "http://localhost:5173/")

public class AuthController {

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtService jwtService;
	
	@PostMapping("/login")
	public ResponseEntity<ResponseStructure<String>> authenticateUser(@RequestBody LoginRequest loginRequest) {
		ResponseStructure<String> response = new ResponseStructure<>();
		try {
			log.info("User login attempt for email: {}", loginRequest.getEmail());
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
			String jwtToken = jwtService.generateToken(authentication.getName());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Login successful");
			response.setData(jwtToken);
			log.info("User logged in successfully for username: {}", loginRequest.getEmail());
			return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (AuthenticationException e) {
			log.error("Login failed for email: {}", loginRequest.getEmail(), e);

			response.setStatusCode(HttpStatus.UNAUTHORIZED.value());
			response.setMessage("Invalid email or password");
			response.setData(null);

			return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
		}
	}
}
