package com.appsoft.springproject.serviceimpl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appsoft.springproject.dto.UserDto;
import com.appsoft.springproject.model.User;
import com.appsoft.springproject.repository.UserRepository;
import com.appsoft.springproject.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private   UserRepository userRepository;
	
	@Autowired
	private ModelMapper mapper;

	@Override
	public void userSignup(UserDto userDto) {
		 
		//User user = mapper.map(userDto, User.class);
   		userRepository.save(mapper.map(userDto, User.class));
	}

	@Override
	public UserDto userLogin(String username, String password) {
		 
		User user = userRepository.findByUserNameAndPassword(username, password);
		return mapper.map(user, UserDto.class);
	}

	@Override
	public UserDto getUserByEmail(String email) {
		
		//User user = userRepository.findByEmail(email);
		return mapper.map(userRepository.findByEmail(email), UserDto.class);
	}

	@Override
	public UserDto getUserByUsername(String username) {
		 
		return mapper.map(userRepository.findByUserName(username), UserDto.class);
	}

}
