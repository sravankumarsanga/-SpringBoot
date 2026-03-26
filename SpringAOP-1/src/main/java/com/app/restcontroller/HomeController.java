package com.app.restcontroller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import  org.springframework.web.bind.annotation.RestController;

import com.app.entity.Student;
import com.app.service.StudentService;

@RequestMapping("/students")
@RestController
public class HomeController {
	
	StudentService service;
	
	
	public HomeController(StudentService service) {
		super();
		this.service = service;
	}


	@PostMapping
	public String saveStudent(@RequestBody Student student)
	{
		service.saveStudent(student);
		return "saved Student";
	}
	
	
	@GetMapping
	public List <Student>  getAllStudents()
	{
		return service.getAllStudents();
	}
	@PutMapping("/{id}")
	public String updateStudent(@PathVariable int id,@RequestBody Student student)
	{
		Student oldStudent=service.getStudentById(id);
		oldStudent.setId(student.getId());
		oldStudent.setName(student.getName());
		oldStudent.setDepartment(student.getDepartment());
		oldStudent.setMarks(student.getMarks());
		service.saveStudent(oldStudent);
		return "Updated Student";
	}
	
	@DeleteMapping("/{id}")
	public String DeletedStudent(@PathVariable int id)
	{
		service.deleteById(id);
		return "Deleted Student";
		
	}
	
	
	
	
}
