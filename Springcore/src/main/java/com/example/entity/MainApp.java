package com.example.entity;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
	     AnnotationConfigApplicationContext   context = new AnnotationConfigApplicationContext(Config.class);
	     Student std = context.getBean(Student.class);
	     System.out.println(std);
	     Student std1 = context.getBean(Student.class);
	     System.out.println(std1);
	     
	}
}
