package com.sk.EmployeeCrud.service;

import java.util.List;

import com.sk.EmployeeCrud.entity.Employee;

public interface EmployeeService {
	
	List<Employee>getAllEmployee() throws Exception;
	
	Employee getAnEmployee(int empId);
	
	Employee saveEmployee(Employee employee);
	
	Employee updateEmployee(Employee employee);
	
	void deleteEmployee(int empId);
}
