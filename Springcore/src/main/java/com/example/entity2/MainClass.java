package com.example.entity2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainClass {
	
	public static void main(String[] args) {
		ApplicationContext ctxt = new AnnotationConfigApplicationContext(EmployeeConfig.class);
		Employee emp1 = ctxt.getBean(Employee.class);
		
		System.out.println(emp1);
//		ctxt.close();
	}

}
