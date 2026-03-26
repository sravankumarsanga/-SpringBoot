package com.app.entity;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {


	private JdbcTemplate jdbctemplate;

	public EmployeeDaoImpl(JdbcTemplate jdbctemplate) {
		super();
		this.jdbctemplate = jdbctemplate;
	}

	RowMapper<Employee> rm = ((ResultSet rs, int Rownum) -> {
		Employee emp = new Employee();
		emp.setEmpId(rs.getInt(1));
		emp.setEmpName(rs.getString(2));
		emp.setDepartment(rs.getString(3));
		emp.setAddress(rs.getString(4));
		return emp;
	});

	@Override
	public void insertdata(Employee emp) {
		String query = "insert into Employees(empId,empName,Department,Address) values (?,?,?,?)";
		int row = jdbctemplate.update(query, emp.getEmpId(), emp.getEmpName(), emp.getDepartment(), emp.getAddress());
		System.out.println(" inserted row" + row);
	}

	@Override
	public void getallEmployees() {
		String query = "Select * from Employees";
		List<Employee> row = jdbctemplate.query(query, rm);
		for(Employee emp :row)
		{
			System.out.println(emp);
		}
	}

	@Override
	public void updateData(Employee emp) {
		String query = "update Employees set empName=? where empId=?";
		int row = jdbctemplate.update(query, emp.getEmpName(), emp.getEmpId()); 
		System.out.println(" updated row " + row);
	}

	@Override
	public void delete(Employee emp) {
	   String query="delete from Employees where empId=?";
	   int row =jdbctemplate.update(query,emp.getEmpId());
	   System.out.println(row+" deleted ");
		
	}

}
