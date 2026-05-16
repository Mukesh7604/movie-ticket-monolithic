package com.htc.movieticketbooking.service;

import java.util.List;
import java.util.Optional;

import com.htc.movieticketbooking.dto.UserDTO;
import com.htc.movieticketbooking.dto.UserResponseDTO;
import com.htc.movieticketbooking.entity.Users;
import com.htc.movieticketbooking.exception.UserAlreadyPresentException;
import com.htc.movieticketbooking.exception.UserNotFoundException;

public interface UserService {
	UserResponseDTO registerUser(UserDTO userDTO) throws UserAlreadyPresentException;
	UserResponseDTO updateUser(Users user) throws UserNotFoundException;
	boolean removeUser(int userId) throws UserNotFoundException;
	UserResponseDTO findByUserId(int userId) throws UserNotFoundException;
	List<UserResponseDTO> findAllUsers();
	boolean loginUser(String userEmail,String userPassword);
	UserResponseDTO findUserByEmail(String userEmail) throws UserNotFoundException;
	
	
	
}
