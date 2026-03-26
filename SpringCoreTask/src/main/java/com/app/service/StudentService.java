package com.app.service;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Student;
import com.app.repos.StudentRepo;

@Service
public class StudentService {
	@Autowired
	private StudentRepo repo;
	 public void addStudent()
	 {
		 Student std = new Student();
		 Scanner sc = new Scanner(System.in);
		 int id=sc.nextInt();
		 std.setId(id);
		 String name=sc.next();
		 std.setName(name);
		 String address =sc.next();
		 std.setAddress(address);
		 repo.saveStudent(std);
		 sc.close();
	 }
	 
	 public void displayStudent()
	 {
		 repo.getAllStudents();
	 }

}
