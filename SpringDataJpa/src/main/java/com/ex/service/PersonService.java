package com.ex.service;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.stereotype.Service;

import com.ex.entity.Person;
import com.ex.repos.PersonRepository;

@Service
public class PersonService {
	private final PersonRepository repo;

	public PersonService(PersonRepository repo) {
		super();
		this.repo = repo;
	}

	public void save(Person person) {
		repo.save(person);
	}

	public List<Person> getPersons() {
		return repo.findAll();
	}

	public void deletePerson(int id) {
		repo.deleteById(id);
		System.out.println(" success deleted");
	}

	public void update(int id) {
		Optional<Person> optionalPerson = repo.findById(id);

		if (optionalPerson.isPresent()) {
			Person person = optionalPerson.get(); // get existing record

			Scanner sc = new Scanner(System.in);

			System.out.println("Enter new Name:");
			String updateName = sc.next();

			System.out.println("Enter new Address:");
			String updateAddress = sc.next();

			// Update fields
			person.setpName(updateName);
			person.setpAddress(updateAddress);

			// Save updated entity
			repo.save(person);
			
			sc.close();

			System.out.println("✅ Person updated successfully!");
		} else {
			System.out.println("❌ Person with ID " + id + " not found!");
		}
	}

}
