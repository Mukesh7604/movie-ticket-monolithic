package com.htc.movieticketbooking.dto;

import com.htc.movieticketbooking.enums.Role;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDTO {
	
	private int userId;
	
	@NotBlank(message = "First name is required")
	@Size(min = 5, max = 15, message = "First name must be between 5 and 15 characters")
    private String firstName;
	@NotBlank(message = "Last name is required")
	@Size(min = 5, max = 15, message = "Last name must be between 5 and 15 characters")
    private String lastName;
	@NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String userEmail;
	@NotBlank(message = "Password is required")
	@Size(min = 8, message = "Password must be at least 8 characters long")
    @Pattern(
        regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,}$",
        message = "Password must contain at least 1 uppercase letter, 1 number, and 1 special character"
    )
    private String password;
	
	
	private Role role;

}
