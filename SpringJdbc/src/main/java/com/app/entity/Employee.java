package com.app.entity;

import org.springframework.stereotype.Component;

@Component
public class Employee {
     private int empId;
     private String empName;
     private String Department;
     private String Address;
	 public Employee(int empId, String empName, String department, String address) {
		super();
		this.empId = empId;
		this.empName = empName;
		Department = department;
		Address = address;
	 }
	 
	 public Employee() {
		super();
		// TODO Auto-generated constructor stub
	 }
	 public int getEmpId() {
		 return empId;
	 }
	 public void setEmpId(int empId) {
		 this.empId = empId;
	 }
	 public String getEmpName() {
		 return empName;
	 }
	 public void setEmpName(String empName) {
		 this.empName = empName;
	 }
	 public String getDepartment() {
		 return Department;
	 }
	 public void setDepartment(String department) {
		 Department = department;
	 }
	 public String getAddress() {
		 return Address;
	 }
	 public void setAddress(String address) {
		 Address = address;
	 }
	 @Override
	 public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", Department=" + Department + ", Address="
				+ Address + "]";
	 }
     
}
