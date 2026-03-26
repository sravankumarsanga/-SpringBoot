package com.app.entity;

public interface EmployeeDao {
	  void insertdata(Employee emp);
	  void getallEmployees();
	  void updateData(Employee emp);
	  void delete(Employee emp);
}
