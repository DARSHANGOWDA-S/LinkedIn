package com.goggle.linkedin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.goggle.linkedin.entity.User;
import com.goggle.linkedin.service.UserService;

@RestController
public class UserController {

	@Autowired
	UserService service;
	
	@PostMapping("/users")
	public ResponseEntity<?> saveUser(@RequestBody User u)  {
		return service.saveUser(u);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
