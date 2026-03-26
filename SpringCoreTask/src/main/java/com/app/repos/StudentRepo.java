package com.app.repos;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.app.model.Student;
@Repository
public class StudentRepo {

	ArrayList <Student>students =  new ArrayList<Student>();
	public  void saveStudent(Student s)
	{
		students.add(s);
		System.out.println("Successfully added");
	}
	public  void getAllStudents()
	{
		for(Student s:students)
		{
			System.out.println(s);
		}
	}

}
