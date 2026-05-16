package com.htc.movieticketbooking.serviceimpl;

import java.security.PrivateKey;
import java.util.List;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.htc.movieticketbooking.dto.UserDTO;
import com.htc.movieticketbooking.dto.UserResponseDTO;
import com.htc.movieticketbooking.entity.Users;
import com.htc.movieticketbooking.exception.UserAlreadyPresentException;
import com.htc.movieticketbooking.exception.UserNotFoundException;
import com.htc.movieticketbooking.repository.UserRepository;
import com.htc.movieticketbooking.service.UserService;
import com.htc.movieticketbooking.util.DtoConverter;

@Service
public class UserServiceImpl  implements UserService {
	
	
	private UserRepository userRepository;
	private DtoConverter dtoConverter;

	
	public UserServiceImpl(UserRepository userRepository, DtoConverter dtoConverter) {
		super();
		this.userRepository = userRepository;
		this.dtoConverter = dtoConverter;
		
	}
	@Value("${user.already.exists}")
	private String userExist;
	@Value("${user.not.found}")
	private String userNotFound;

	@Override
	public UserResponseDTO registerUser(UserDTO userDTO) throws UserAlreadyPresentException {
		
		if (userRepository.existsByUserEmail(userDTO.getUserEmail())) {	
			throw new UserAlreadyPresentException(userExist);
		}
		Users user= dtoConverter.convertToEntity(userDTO, Users.class);
		
		Users savedUser = userRepository.save(user);
		
		return dtoConverter.convertToDTO(savedUser, UserResponseDTO.class);
	} 

	@Override
	public boolean loginUser(String userEmail, String userPassword) {
	       Users user=userRepository.findByUserEmail(userEmail);
	     String password=user.getUserPassword();
		if(user!= null && password.equals(userPassword))
		{
			return true;
		}
		return false;
	}
	
	@Override
	public UserResponseDTO findUserByEmail(String userEmail) throws UserNotFoundException {
		Users users=userRepository.findByUserEmail(userEmail);
		if (users == null) {
			throw new UserNotFoundException(userNotFound);
		}
		return dtoConverter.convertToDTO(users, UserResponseDTO.class);	
	}

	@Override
	public UserResponseDTO findByUserId(int userId) throws UserNotFoundException {
		Users user = userRepository.findById(userId).orElseThrow(()->new UserNotFoundException(userNotFound));
		
		return dtoConverter.convertToDTO(user, UserResponseDTO.class);
		
	}
	
	@Override
	public UserResponseDTO updateUser(Users user) throws UserNotFoundException {
//	    Users existingUser = userRepository.findById(user.getUserId())
//	            .orElseThrow(() -> new UserNotFoundException(userNotFound));
	    
	    Users existingUser=userRepository.findByUserEmail(user.getUserEmail());
	    		if(existingUser==null)
	    		{
	    			throw new UserNotFoundException(userNotFound);
	    		}
	    
	    existingUser.setFirstName(user.getFirstName());
	    existingUser.setLastName(user.getLastName());
	    existingUser.setUserEmail(user.getUserEmail());
	    existingUser.setUserPassword(user.getUserPassword());

	    Users updatedUser = userRepository.save(existingUser);
	    return dtoConverter.convertToDTO(updatedUser, UserResponseDTO.class);	
	}

	@Override
	public boolean removeUser(int userId) throws UserNotFoundException {
		if (!userRepository.existsById(userId)) { 
	        throw new UserNotFoundException(userNotFound);
	    } 
		userRepository.deleteById(userId);
	    return true;
	}

	@Override
	public List<UserResponseDTO> findAllUsers() {
		List<Users> users = userRepository.findAll();
		return dtoConverter.convertToDTOList(users, UserResponseDTO.class);
	}	
}
