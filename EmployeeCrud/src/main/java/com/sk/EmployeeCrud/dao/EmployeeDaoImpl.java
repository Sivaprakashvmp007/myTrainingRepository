package com.sk.EmployeeCrud.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.sk.EmployeeCrud.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

	Employee employee = new Employee();
	private EntityManager em;

	@Autowired
	public EmployeeDaoImpl(EntityManager em) {
		super();
		this.em = em;
	}

	@Transactional
	@Override
	public List<Employee> getAllEmployee() throws Exception {
		List<Employee> empList = new ArrayList<Employee>();
		try {
			TypedQuery<Employee> typedQuery = em.createQuery("From Employee", Employee.class);
			empList = typedQuery.getResultList();
			return empList;

		} catch (Exception e) {
			throw new Exception("Exception occured in getAllEmployee...");
		}
	}

	@Override
	public Employee getAnEmployee(int empId) {

		employee = em.find(Employee.class, empId);

		return employee;
	}


	@Override
	public String deleteEmployee(int employeeId) {

		employee = em.find(Employee.class, employeeId);
		if (employee != null) {
			em.remove(employee);
		}
		String lastname = employee.getLastName();
		String fullName = employee.getFirstName().concat(lastname);
		return "Employee record of "+fullName+" got deleted successfully from the database..";
	}

	@Override
	public Employee updateEmployee(Employee existingEmployee) {
		int existingEmpId = existingEmployee.getEmployeeId();
		String newlocation = existingEmployee.getLocation();
		Employee updatedEmployee = em.find(Employee.class,existingEmpId);
		
		if (updatedEmployee!=null) {
			updatedEmployee.setLocation(newlocation);
		}
		em.merge(updatedEmployee);
		return updatedEmployee;
	}
	

	@Override
	public Employee saveEmployee(Employee employee) {
		
		em.merge(employee);
		return employee;
	}

}
