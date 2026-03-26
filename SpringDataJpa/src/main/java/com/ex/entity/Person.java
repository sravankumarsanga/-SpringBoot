package com.ex.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="persondetails")
public class Person {
	@Id
	private int pid;
	private String pName;
	private String pAddress;
	@OneToOne
    @JoinColumn(name = "passportId")
	private Passport passport;
	
	
	public Person(Passport passport) {
		super();
		this.passport = passport;
	}
	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Person(int pid, String pName, String pAddress) {
		super();
		this.pid = pid;
		this.pName = pName;
		this.pAddress = pAddress;
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getpName() {
		return pName;
	}
	public void setpName(String pName) {
		this.pName = pName;
	}
	public String getpAddress() {
		return pAddress;
	}
	public void setpAddress(String pAddress) {
		this.pAddress = pAddress;
	}
	public Passport getPassport() {
		return passport;
	}
	public void setPassport(Passport passport) {
		this.passport = passport;
	}
	@Override
	public String toString() {
		return "Person [pid=" + pid + ", pName=" + pName + ", pAddress=" + pAddress + ", passport=" + passport + "]";
	}
	

}
