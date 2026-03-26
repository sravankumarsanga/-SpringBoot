package com.app.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.config.Coonfig;
import com.app.service.StudentService;

public class Mainapp {
     public static void main(String[] args) {
		    ApplicationContext context = new  AnnotationConfigApplicationContext(Coonfig.class);
		    StudentService service =context.getBean(StudentService.class);
		    service.addStudent();
		    service.displayStudent();
	}
}
