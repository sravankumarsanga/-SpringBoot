package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.entity.Users;
import com.repo.UserRepo;

@Service
public class UserService {
	
	@Autowired
	private UserRepo repo;
	@Autowired
	AuthenticationManager authManager;
	
	@Autowired
	private JWTService jwtservice;
	
	private BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder(12);
	
	public Users register(Users user)
	{
		user.setPassword(bcrypt.encode(user.getPassword()));
		  return  repo.save(user);
	}
	
	
	public List<Users> getAllUsers()
	{
		return repo.findAll();
		
	}

	
	public String verify(Users user) {
		Authentication auth =authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
		
		if(auth.isAuthenticated())
		return jwtservice.getToken(user.getUsername());
		
		return "fail";
	}
	

}
