package com.goggle.linkedin.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.goggle.linkedin.Repository.UserRepository;
import com.goggle.linkedin.entity.User;

@Repository
public class UserDao {

	@Autowired
	UserRepository repository;

	public User saveUser(User u) {
		// TODO Auto-generated method stub
		
		
		
		
		return repository.save(u);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
