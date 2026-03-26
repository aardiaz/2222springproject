package com.appsoft.springproject.model;

import com.appsoft.springproject.constants.Gender;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
@Entity
@Table(name = "users")
public class User {
	@Id
	private String userId;
	private String firstName;
	private String lastName;
	private String email;
	private String userName;
	private String password;
	@Enumerated(EnumType.STRING)
	private Gender gender;
	private String about;
	private String role;
}
