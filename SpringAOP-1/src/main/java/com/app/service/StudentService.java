package com.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;


import com.app.entity.Student;
import com.app.repo.StudentRepo;

@Service
public class StudentService {

    private final StudentRepo repo;

    public StudentService(StudentRepo repo) {
        this.repo = repo;
    }

    public void saveStudent(Student std) {
        if (std.getId() <= 0) {  // Exception occurs here
            throw new RuntimeException("Id must be greater than zero");
        }
        repo.save(std);
        System.out.println("Successfully Saved Method");
    }

    public List<Student> getAllStudents() {
        List<Student> stdList = repo.findAll();
		return stdList;
    }
    
    
    public Student getStudentById(int id)
    {
    	Optional<Student> std = repo.findById(id);
    	if(std!=null)
    	{
    		Student ExistingStudent= std.get();
    		return ExistingStudent;
    	}
		return null;
    }
    
    
    public String deleteById(int id)
    {
    	repo.deleteById(id);
		return "Student Deleted";
    	
    }
    
    
}
