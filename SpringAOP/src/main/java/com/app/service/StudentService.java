package com.app.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.app.entity.Student;
import com.app.repo.StudentRepo;

@Service
public class StudentService {
	private StudentRepo repo;

	public StudentService(StudentRepo repo) {
		super();
		this.repo = repo;
	}
	
	public void saveStudent(Student std)
	{
		repo.save(std);
		System.out.println("Successfully Saved Method");
	}
	
	public void getAllStudents()
	{
		List<Student>  stdlist = repo.findAll();
	  System.out.println(stdlist);
	}

}
