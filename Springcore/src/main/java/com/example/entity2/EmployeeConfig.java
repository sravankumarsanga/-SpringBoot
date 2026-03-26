package com.example.entity2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeConfig {

	@Bean
	public Department it() {
		return new Department(1, "IT");
	}
	
	@Bean
	public Department hr() {
		return new Department(2, "HR");
	}
	
	@Bean
	public Employee emp() {
		return new Employee(it());
	}
}
