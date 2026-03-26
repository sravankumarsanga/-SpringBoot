package com.example.entity1;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config1.class);
		Person person = context.getBean(Person.class);
		System.out.println(person);

	}

}
