package com.example.entity;

//import org.springframework.beans.factory.annotation.Value;

public class Laptop {
//	@Value("2030")
    private int year;
//	@Value("Pavilion")
    private String 	model;
	public Laptop() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Laptop(int year, String model) {
		super();
		this.year = year;
		this.model = model;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	@Override
	public String toString() {
		return "Laptop [year=" + year + ", model=" + model + "]";
	}
    
}
