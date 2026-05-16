package com.htc.movieticketbooking.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.htc.movieticketbooking.dto.UserDTO;
import com.htc.movieticketbooking.dto.UserResponseDTO;
import com.htc.movieticketbooking.entity.Users;
import com.htc.movieticketbooking.exception.UserAlreadyPresentException;
import com.htc.movieticketbooking.exception.UserNotFoundException;
import com.htc.movieticketbooking.serviceimpl.UserServiceImpl;
import com.htc.movieticketbooking.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@Validated
@RestController
@RequestMapping("/v1/ticketbooking/user")
@CrossOrigin(origins = "http://localhost:5173/")

public class UserController {
	
	
	private UserServiceImpl userServiceImpl;
	
	private PasswordEncoder passwordEncoder;
	
	public UserController(UserServiceImpl userServiceImpl,PasswordEncoder passwordEncoder) {
		super();
		this.userServiceImpl = userServiceImpl;
		this.passwordEncoder=passwordEncoder;
	}
	
	@Value("${user.register.success}")
	private String saveUser;

	@Operation(summary = "save user")
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<UserResponseDTO>> registerUser(@Valid @RequestBody UserDTO userDTO)
			throws UserAlreadyPresentException {
		String password=passwordEncoder.encode(userDTO.getPassword());
		userDTO.setPassword(password);
		UserResponseDTO registeredUser = userServiceImpl.registerUser(userDTO);
		ResponseStructure<UserResponseDTO> response = new ResponseStructure<>();
		response.setData(registeredUser);
		response.setMessage(saveUser);
		response.setStatusCode(HttpStatus.CREATED.value());
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	@Value("${user.login.success}")
	private String loginSuccess;
	
	@Value("${user.login.failed}")
	private String loginUnSuccess;

	@Operation(summary = "login user")
	@PostMapping("/login")
	public ResponseEntity<ResponseStructure<Boolean>> loginUser(@RequestParam String userEmail,
			@RequestParam String userPassword) {
		boolean isValid = userServiceImpl.loginUser(userEmail, userPassword);

		ResponseStructure<Boolean> response = new ResponseStructure<>();
		response.setData(isValid);
		response.setMessage(isValid ? loginSuccess :loginUnSuccess);
		response.setStatusCode(isValid ? HttpStatus.OK.value() : HttpStatus.UNAUTHORIZED.value());

		return ResponseEntity.status((isValid ? HttpStatus.OK : HttpStatus.UNAUTHORIZED)).body(response);
	}
	
	@Value("${user.found}")
	private String userFound;

	@Operation(summary = "find user by email")
	@GetMapping("/email/{userEmail}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ResponseStructure<UserResponseDTO>> findUserByEmail(@PathVariable String userEmail)
			throws UserNotFoundException {
		UserResponseDTO user = userServiceImpl.findUserByEmail(userEmail);

		ResponseStructure<UserResponseDTO> response = new ResponseStructure<>();
		response.setData(user);
		response.setMessage(userFound);
		response.setStatusCode(HttpStatus.OK.value());

		return ResponseEntity.ok(response);
	}
	
	
	@Operation(summary = "find user by id")
	@GetMapping("/userId/{userId}")
	public ResponseEntity<ResponseStructure<UserResponseDTO>> findByUserId(@PathVariable int userId)
			throws UserNotFoundException {
		UserResponseDTO user = userServiceImpl.findByUserId(userId);

		ResponseStructure<UserResponseDTO> response = new ResponseStructure<>();
		response.setData(user);
		response.setMessage(userFound);
		response.setStatusCode(HttpStatus.OK.value());

		return ResponseEntity.ok(response);
	}
	@Value("${user.updated.success}")
	private String updateUser;

	@Operation(summary = "update user")
	@PutMapping
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<ResponseStructure<UserResponseDTO>> updateUser(@Valid @RequestBody Users user) throws UserNotFoundException {
		UserResponseDTO updatedUser = userServiceImpl.updateUser(user);

		ResponseStructure<UserResponseDTO> response = new ResponseStructure<>();
		response.setData(updatedUser);
		response.setMessage(updateUser);
		response.setStatusCode(HttpStatus.OK.value());

		return ResponseEntity.ok(response);
	}

	@Value("${user.deleted.success}")
	private String deleteSuccess;
	@Operation(summary = "delete user by id")
	@DeleteMapping("/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ResponseStructure<String>> removeUser(@PathVariable int userId) throws UserNotFoundException {
	   userServiceImpl.removeUser(userId);

		ResponseStructure<String> response = new ResponseStructure<>();
		response.setData(deleteSuccess);
		response.setMessage(deleteSuccess);
		response.setStatusCode(HttpStatus.OK.value());

		return ResponseEntity.ok(response);
	}

	@Value("${user.alldetails}")
	private String getall;
	
	@Operation(summary = "getting all user")
	@GetMapping("/alluser")
	 @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<ResponseStructure<List<UserResponseDTO>>> findAllUsers() {
		List<UserResponseDTO> users = userServiceImpl.findAllUsers();

		ResponseStructure<List<UserResponseDTO>> response = new ResponseStructure<>();
		response.setData(users);
		response.setMessage(getall);
		response.setStatusCode(HttpStatus.OK.value());

		return ResponseEntity.ok(response);
	}

}
