package com.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.app.entity.Student;
import com.app.service.StudentService;

@SpringBootApplication
public class SpringAopApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SpringAopApplication.class, args);
		
	}

	@Autowired
	private StudentService service;

	
	@Override
	public void run(String... args) throws Exception {
		Student std = new Student();
		try
		{
			int id=101;
			if(id<=0)
			{
				throw new RuntimeException("id must be greater than Zero");
			}
		std.setId(id);
		std.setName("sravan");
		std.setDepartment("IT");
		std.setMarks(100);
	    service.saveStudent(std);
	    service.getAllStudents();
		}
		catch(Exception e)
		{ 
			System.out.println( " Exception is occured"+e.toString());
			
		}
		
	}

}
