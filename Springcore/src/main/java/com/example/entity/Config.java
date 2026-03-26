package com.example.entity;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "com.example.entity")
@PropertySource("classpath:application.properties")
public class Config {

	@Bean("acer")
	public Laptop getLaptop() {
		return new Laptop();
	}


	@Bean("hp")
	public Laptop getLaptop1() {
		return new Laptop();
	}

	@Bean
//	@Scope("prototype")
	public Student getStudent() {
		return new Student(getLaptop());
	}

}
