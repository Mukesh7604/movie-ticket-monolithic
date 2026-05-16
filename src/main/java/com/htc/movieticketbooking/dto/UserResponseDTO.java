package com.htc.movieticketbooking.dto;

import com.htc.movieticketbooking.enums.Role;

import lombok.Data;

@Data
public class UserResponseDTO {

	private int userId;
    private String firstName;
    private String lastName;
    private String userEmail;
    private Role role;
  
}
