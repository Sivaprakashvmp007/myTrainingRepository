package com.sk.EmployeeCrud.dao;

import java.util.List;

import com.sk.EmployeeCrud.entity.Employee;

public interface EmployeeDao {
	
	 List<Employee> getAllEmployee() throws Exception;
	 Employee getAnEmployee(int employeeId);
	 Employee saveEmployee(Employee employee);
	 String deleteEmployee(int employeeId);
	 Employee updateEmployee(Employee employee);
	 
	
}
