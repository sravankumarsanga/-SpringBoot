package com.app.service;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.app.dao.EmployeeDao;
import com.app.model.Employees;

@Service
public class EmployeeService {

  
	@Autowired
	private EmployeeDao employeedao;
	@Autowired
	private Employees emp;

   
	public void saveEmployees()
	{
		Scanner sc = new Scanner(System.in);
		int id=sc.nextInt();
		emp.setId(id);
		String name=sc.next();
		emp.setName(name);
		String department =sc.next();
		emp.setDepartment(department);
		double salary =sc.nextDouble();
		emp.setSalary(salary);
		employeedao.insertEmployee(emp);
		sc.close();
	}
	
	public void getEmployyess()
	{
		List <Employees> list = employeedao.getAllEmployees();
		for(Employees e:list)
		{
			System.out.println(e);
		}
		
	}
	

}
