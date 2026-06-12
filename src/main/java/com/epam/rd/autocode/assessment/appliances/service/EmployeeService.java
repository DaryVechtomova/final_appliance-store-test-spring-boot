package com.epam.rd.autocode.assessment.appliances.service;

import java.util.List;
import java.util.Optional;

import com.epam.rd.autocode.assessment.appliances.model.Employee;

public interface EmployeeService {
	List<Employee> getAllEmployees();
	
	Optional<Employee> getEmployeeById(Long id);
	
	Employee saveEmployee(Employee employee);
	
	void deleteEmployeeById(Long id);
}
