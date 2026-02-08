package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.Users;
import com.example.demo.repository.UserDetailsRepo;

@Service
public class UserService {
	
//	BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder(12);
	
	 @Autowired
	    private PasswordEncoder passwordEncoder;

	@Autowired
	UserDetailsRepo repo;
	

	public void addUser(Users user) {
		// TODO Auto-generated method stub
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		repo.save(user);
		
	}

}
