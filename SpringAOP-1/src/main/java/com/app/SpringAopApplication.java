package com.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.app.entity.Student;
import com.app.service.StudentService;

@SpringBootApplication
public class SpringAopApplication{

	public static void main(String[] args) {
		SpringApplication.run(SpringAopApplication.class, args);

	}
//
//	@Autowired
//	private StudentService service;
//
//	@Override
//	public void run(String... args) throws Exception {
//
//		// Normal student (works fine)
//		Student std = new Student();
//		std.setId(1);
//		std.setName("Sravan");
//		std.setDepartment("IT");
//		std.setMarks(100);
//		service.saveStudent(std);
//		service.getAllStudents();
//
//		System.out.println("\n--- Now testing exception scenario ---\n");
//
//		// Student with invalid id to trigger exception
//		Student badStd = new Student();
//		badStd.setId(0); // triggers exception in service
//		badStd.setName("Test");
//		badStd.setDepartment("CS");
//		badStd.setMarks(50);
//
//		try {
//			service.saveStudent(badStd);
//		} catch (Exception e) {
//			System.out.println("Exception caught in main: " + e.getMessage());
//		}
//	}

}
