package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.Users;
import com.app.service.UserService;

@RestController("/users")
public class UserController {
	
	
	@Autowired
	private UserService service;
	
	@PostMapping
	public Users register(@RequestBody Users user)
	{
		return service.register(user);
	}
	
	
	@GetMapping
	public List<Users> getAllUsers()
	{
		return service.getAllUsers();
	}
	
	
	

}
