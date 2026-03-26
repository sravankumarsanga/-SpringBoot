package com.ex.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ex.entity.Passport;
import com.ex.repos.PassportRepository;

@Service
public class PassportService {
	
	private PassportRepository repo;

	public PassportService(PassportRepository repo) {
		super();
		this.repo = repo;
	}
	
	public void  savePassport(Passport passport)
	{
		repo.save(passport);
	}
	public List <Passport> getAllPassports()
	{
		return repo.findAll();
		
	}

}
