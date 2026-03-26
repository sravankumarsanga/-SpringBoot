package com.app.entity;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Scanner;

@Service
public class EmployeeService {

    private final EmployeeDao dao;

    public EmployeeService(EmployeeDao dao) {
        this.dao = dao;
    }

    public void addEmployee(Employee emp) {
        dao.save(emp);
    }

    public List<Employee> getEmployees() {
        return dao.getAll();
    }
    
    public Employee getEmployeeById(int id)
    {
    	return dao.getById(id);
    }
    public void deleteById(int id)
    {
    	dao.delete(id);
    	System.out.println("sucess fully deleted");
    }
    public void UpdateById(int id)
    {  
    	Employee emp =dao.getById(id);
    	Scanner sc = new Scanner(System.in);
    	if(emp!=null)
    	{
    		System.out.println("Enter a name:");
    		String updatename=sc.next();
    		emp.setName(updatename);
    		System.out.println("Enter a Salary");
    	
    		double  UpdateSalary=sc.nextDouble();
    		
    		emp.setSalary(UpdateSalary);
    	}
    	dao.update(emp);
    }
    
    
}
