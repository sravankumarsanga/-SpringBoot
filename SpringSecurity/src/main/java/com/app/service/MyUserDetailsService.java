package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.app.entity.UserPrincipal;
import com.app.entity.Users;
import com.app.repo.UserRepo;

@Service
public class MyUserDetailsService implements UserDetailsService {

//	@Autowired
//	private UserRepo repo;
//	
//	@Override
//	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
////		// TODO Auto-generated method stub
////		Users user = repo.findByUserName(userName);
////		if(user==null)
////		{
////		 throw new UsernameNotFoundException("user not found");
////		}
////		
////		return new UserPrincipal(user);
//	}

}
