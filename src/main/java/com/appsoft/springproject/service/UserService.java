package com.appsoft.springproject.service;

import com.appsoft.springproject.dto.UserDto;
import com.appsoft.springproject.model.User;

public interface UserService {

	void userSignup(UserDto user);

	UserDto userLogin(String username, String password);

	UserDto  getUserByEmail(String email);

	UserDto getUserByUsername(String username);
}
