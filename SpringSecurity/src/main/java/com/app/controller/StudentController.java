package com.app.controller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.Student;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class StudentController {
	
	List<Student> students = new ArrayList(List.of(new Student(1,"sravan",70),new Student(2,"ganesh",80)));

	@GetMapping("/students")
	public List<Student> getStudents()
	{
		return students;
		
	}
	
	
	@GetMapping("/token")
     public CsrfToken getcsrf(HttpServletRequest request)
     {
		return (CsrfToken) request.getAttribute("_csrf");
    	 
     }

}
