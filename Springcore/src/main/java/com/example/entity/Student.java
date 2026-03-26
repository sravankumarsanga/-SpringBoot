package com.example.entity;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class Student {
//	@Value("101")
	@Value("${app.stdId}")
	private int stdId;
//	@Value("sravan")
	@Value("${app.stdName}")
	private String stdName;
//	@Value("EIE")
	private String branch;
	private Laptop laptop;
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(@Qualifier("hp")Laptop laptop) {
		super();
		this.laptop = laptop;
	}

	public Student(int stdId, String stdName, String branch) {
		super();
		this.stdId = stdId;
		this.stdName = stdName;
		this.branch = branch;
	}
	
	public Student(int stdId, String stdName, String branch,@Qualifier("acer") Laptop laptop) {
		super();
		this.stdId = stdId;
		this.stdName = stdName;
		this.branch = branch;
		this.laptop = laptop;
	}
	public int getStdId() {
		return stdId;
	}
	public void setStdId(int stdId) {
		this.stdId = stdId;
	}
	public String getStdName() {
		return stdName;
	}
	public void setStdName(String stdName) {
		this.stdName = stdName;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public Laptop getLaptop() {
		return laptop;
	}
	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}
	@Override
	public String toString() {
		return "Student [stdId=" + stdId + ", stdName=" + stdName + ", branch=" + branch + ", laptop=" + laptop + "]";
	}
	
	
	

}
