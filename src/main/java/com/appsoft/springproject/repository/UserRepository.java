package com.appsoft.springproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.appsoft.springproject.model.User;

public interface UserRepository extends JpaRepository<User, String> {

	User findByUserNameAndPassword(String username, String password);
	User findByEmail(String email);
	User findByUserName(String username);
}
