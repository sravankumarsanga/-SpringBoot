package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Users;
import com.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	
	@Autowired
	private UserService service;
	@PostMapping("/register")
	public Users  register(@RequestBody Users user)
	{
		return service.register(user);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody Users user)
	{
		return service.verify(user);
	}
	
	
	@GetMapping
	public List <Users> getAllUsers()
	{
		return service.getAllUsers();
	}
	

}
