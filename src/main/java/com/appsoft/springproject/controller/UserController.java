package com.appsoft.springproject.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.appsoft.springproject.constants.Gender;
import com.appsoft.springproject.dto.UserDto;
import com.appsoft.springproject.model.User;
import com.appsoft.springproject.repository.ProductRepository;
import com.appsoft.springproject.service.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping({"/users","/"})
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private ProductRepository  prodRepo;
	
	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("prodList",prodRepo.findAll());
		return "CustomerHome";
	}
	
	@GetMapping("/login")
	public String getLogin() {
		
		return "LoginForm";
	}
	
	@GetMapping("/register")
	public String getRegister(Model model) {

		model.addAttribute("genders",Gender.values());
		model.addAttribute("user", new UserDto());
		
		return "SignupForm";
	}
	
	@PostMapping("/register")
	public String userSignup(@Valid @ModelAttribute("user") UserDto userDto, BindingResult result) {

		//generate random user id and set to user object
		if (result.hasErrors()) {
			return "SignupForm";
		}
		
		userDto.setUserId(UUID.randomUUID().toString());
		userService.userSignup(userDto);
		
	    return "LoginForm";
	}
	
	@PostMapping("/login")
	public String postLogin(@ModelAttribute User user,Model model, HttpSession session) {
		
		UserDto usr = userService.userLogin(user.getUserName(), user.getPassword());
		if (usr != null) {
			
			session.setAttribute("activeuser", usr);
			session.setMaxInactiveInterval(500);
			
			if(usr.getRole().equalsIgnoreCase("CUSTOMER")) {
				
				model.addAttribute("prodList",prodRepo.findAll());
				return "CustomerHome";
			}
			
			return "Home";
		 }
		return "LoginForm";
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		
		session.invalidate();//session kill
		return "redirect:login";
	}
	
	@GetMapping("/profile")
	public String getProfile() {
		
		return "Profile";
	}
}
