package com.app.dao;

import java.util.List;

import com.app.model.Employees;

public interface EmployeeDao {
	void insertEmployee(Employees e);

//	Employees getEmployeeById(Employees e);

	List <Employees>getAllEmployees();

	void updateEmployee(Employees e);

	void deleteEmployee(Employees e);

}
