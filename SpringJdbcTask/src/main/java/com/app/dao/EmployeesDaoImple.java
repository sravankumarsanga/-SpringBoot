package com.app.dao;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.app.model.Employees;

@Repository
public class EmployeesDaoImple implements EmployeeDao {

	private JdbcTemplate jdbctemplate;

//	private Employees emp;
//
//	public EmployeesDaoImple(Employees emp) {
//		super();
//		this.emp = emp;
//	}

	public EmployeesDaoImple(JdbcTemplate jdbctemplate) {
		super();
		this.jdbctemplate = jdbctemplate;
	}

	RowMapper<Employees> rm = (ResultSet rs, int rowNum) -> {
		Employees e = new Employees();

		e.setId(rs.getInt(1));
		e.setName(rs.getString(2));
		e.setDepartment(rs.getString(3));
		e.setSalary(rs.getDouble(4));
		return e;
	};

	@Override
	public void insertEmployee(Employees e) {
		String query = "insert into Employeesdetails (id,name,department,salary) values(?,?,?,?)";
		int row = jdbctemplate.update(query, e.getId(), e.getName(), e.getDepartment(), e.getSalary());
		System.out.println(row + "inserted data");
	}

//	@Override
//	public Employees getEmployeeById(Employees e) {
//		String query ="select * from Employeesdetails where id=?";
//		Employees employees =jdbctemplate.query(query,e.getId());
//		return employees;
//	}

	@Override
	public List<Employees> getAllEmployees() {
		String query = "select * from Employeesdetails ";
		return jdbctemplate.query(query, rm);
	}

	@Override
	public void updateEmployee(Employees e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteEmployee(Employees e) {
		// TODO Auto-generated method stub

	}

}
