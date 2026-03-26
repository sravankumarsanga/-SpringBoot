package com.ex.main;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ex.entity.Person;
import com.ex.service.PersonService;

public class MainApp {
	public static void main(String[] args) {

		ApplicationContext context = new AnnotationConfigApplicationContext(Appconfig.class);
		PersonService service = context.getBean(PersonService.class);
		Person person = new Person(101, "sravan", "Hyd");
		service.save(person);
		List<Person> personlist = service.getPersons();
		System.out.println(personlist);

	}
}