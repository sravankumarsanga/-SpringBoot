package com.app.entity;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class EmployeeService {

 
   @Autowired
   Employee emp;
   @Autowired
   EmployeeDao employeedao;

   
   
   public EmployeeService() {
	super();
	// TODO Auto-generated constructor stub
}
   public EmployeeService(Employee emp) {
	super();
	this.emp = emp;
   }
   public EmployeeService(EmployeeDao employeedao) {
	super();
	this.employeedao = employeedao;
   }
   
   private final Scanner sc = new Scanner(System.in);

   public void insertdata() {
	   try
	   {
		int empId = sc.nextInt();
		String empName = sc.next();
		String Department = sc.next();
		String Address = sc.next();
		emp.setEmpId(empId);
		emp.setEmpName(empName);
		emp.setDepartment(Department);
		emp.setAddress(Address);
		employeedao.insertdata(emp);
	   }
	   catch(Exception e)
	   {
		   System.out.println(" Exception is occur due to ");
		   System.out.println(e.toString());
	   }
	}
   public void getemployeedata()
   {
	   employeedao.getallEmployees();
   }
   public void updateData() {
		int empId = sc.nextInt();
		String empName= sc.next();
		emp.setEmpId(empId);
		emp.setEmpName(empName);
		employeedao.updateData(emp);
	}
   
   public void  deletebyId()
   {
	   int empId=sc.nextInt();
	   emp.setEmpId(empId);
	   employeedao.delete(emp);
	   
   }
}
