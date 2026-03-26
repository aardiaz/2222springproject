package com.appsoft.springproject.dto;

import com.appsoft.springproject.constants.Gender;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

	public String userId;
	@NotBlank(message = "First name is required")
	public String firstName;
	@NotBlank(message = "Last name is required")
	public String lastName;
	
	@Email(message = "Email should be valid")
	public String email;
	@NotBlank(message = "Username is required")
	public String userName;
	@Size(min = 4, max = 8, message = "Password must be at least 4 and max is 8 characters long")
	public String password;
	@Enumerated(EnumType.STRING)
	public Gender gender;
	public String about;
	private String role;
}
