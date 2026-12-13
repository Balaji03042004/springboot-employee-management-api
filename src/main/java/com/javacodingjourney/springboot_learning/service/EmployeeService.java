package com.javacodingjourney.springboot_learning.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.javacodingjourney.springboot_learning.exception.ResourceNotFoundException;
import com.javacodingjourney.springboot_learning.model.Employee;
import com.javacodingjourney.springboot_learning.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	 // Business logic for creating an employee
//	public Employee createEmployee(Employee employee)
//	{
//		return employee;
//	}
//	
//	public Employee updateEmployee(int id,Employee employee)
//	{
//		
//		return employee;
//	}
//	
//	public String deleteEmployee(int id)
//	{
//		 return "Employee with ID " + id + " deleted successfully.";
//	}
	
	// business or service layer to connect the database or repository layer
	// here we inject the Repository service to service layer
	private final EmployeeRepository employeeRepository;
	
	// Constructor injection
	public EmployeeService(EmployeeRepository employeeRepository)
	{
		this.employeeRepository=employeeRepository;
	}
	//Pagination concept
	public Page<Employee> getEmployees(int page, int size) {
		Sort sort = Sort.by("name").ascending();
	    Pageable pageable = PageRequest.of(page, size,sort);
	    return employeeRepository.findAll(pageable);
	}
	
	// save employee into database
	public Employee createEmployee(Employee employee)
	{
		return employeeRepository.save(employee);
	}
	
	// update employee into database
	
	  public Employee updateEmployee(Long id, Employee employee) {
		  
		// Find the existing employee
		   Employee existingEmployee =employeeRepository.findById(id)
				   .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));

		// Update employee details
		    existingEmployee.setName(employee.getName());
		    existingEmployee.setCity(employee.getCity());
		    existingEmployee.setRole(employee.getRole());
		    
	        return employeeRepository.save(existingEmployee);
	    }
	//Delete Employee from Database
	  
	  public String deleteEmployee(Long id, Employee employee)
	  {
		  employeeRepository.deleteById(id);
		  return "Employee with ID " + id + " deleted successfully.";
	  }
	  
	  // fetch all Employee
	  public List<Employee> getAllEmployees() {
	        return employeeRepository.findAll();
	    }
	  
	  // Fetch employee by ID
	  public Employee getEmployeeById(Long id) {

		    return employeeRepository.findById(id)
		            .orElseThrow(() -> new ResourceNotFoundException(
		                    "Employee not found with ID: " + id));
		}
}
