package com.goggle.linkedin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.goggle.linkedin.Dao.UserDao;
import com.goggle.linkedin.ResponseStructure.ResponseStructure;
import com.goggle.linkedin.entity.User;

@Service
public class UserService {

	@Autowired
	UserDao dao;

	public ResponseEntity<?> saveUser(User u) {
		// TODO Auto-generated method stub
		User savedUser= dao.saveUser(u);
		
		ResponseStructure rs = new ResponseStructure(201,"User saved Succesfully",savedUser);
		
		return ResponseEntity.status(201).body(rs);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
