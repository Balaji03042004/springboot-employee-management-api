package com.javacodingjourney.springboot_learning.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.javacodingjourney.springboot_learning.dto.EmployeeDTO;
import com.javacodingjourney.springboot_learning.dto.EmployeeMapper;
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
	private static final int MAX_PAGE_SIZE = 100;

	// Constructor injection
	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	// Pagination concept
	private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "name", "city", "role");

	public Page<EmployeeDTO> getEmployees(int page, int size, String sortBy, String direction) {

		// Step 1: Validate sorting parameters
		if (sortBy == null || sortBy.trim().isEmpty()) {
			throw new IllegalArgumentException("Sort field cannot be empty");
		}

		if (direction == null || direction.trim().isEmpty()) {
			throw new IllegalArgumentException("Sort direction cannot be empty");
		}

		// Remove unnecessary leading and trailing spaces
		sortBy = sortBy.trim();
		direction = direction.trim();

		// Step 2: Validate sorting field
		if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
			throw new IllegalArgumentException("Invalid sort field: " + sortBy);
		}

		// Step 3: Validate sorting direction
		if (!direction.equalsIgnoreCase("asc") && !direction.equalsIgnoreCase("desc")) {
			throw new IllegalArgumentException("Invalid sort direction: " + direction);
		}

		// Step 4: Validate page number
		if (page < 0) {
			throw new IllegalArgumentException("Page number cannot be negative");
		}

		// Step 5: Validate page size
		if (size <= 0) {
			throw new IllegalArgumentException("Page size must be greater than zero");
		}

		// Step 6: Validate maximum page size
		if (size > MAX_PAGE_SIZE) {
			throw new IllegalArgumentException("Page size cannot exceed " + MAX_PAGE_SIZE);
		}

		// Step 7: Create dynamic sorting
		Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);

		// Step 8: Create pagination
		Pageable pageable = PageRequest.of(page, size, sort);

		// Step 9: Fetch employees and convert Entity into DTO
		return employeeRepository.findAll(pageable).map(employee -> EmployeeMapper.toDTO(employee));
	}

	// save employee into database
//	public Employee createEmployee(Employee employee)
//	{
//		return employeeRepository.save(employee);
//	}

	public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {

		// Step 1: Convert DTO into Entity
		Employee employee = EmployeeMapper.toEntity(employeeDTO);

		// Step 2: Save Entity into database
		Employee savedEmployee = employeeRepository.save(employee);

		// Step 3: Convert saved Entity back into DTO
		return EmployeeMapper.toDTO(savedEmployee);
	}

	// update employee into database

//	  public Employee updateEmployee(Long id, Employee employee) {
//		  
//		// Find the existing employee
//		   Employee existingEmployee =employeeRepository.findById(id)
//				   .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
//
//		// Update employee details
//		    existingEmployee.setName(employee.getName());
//		    existingEmployee.setCity(employee.getCity());
//		    existingEmployee.setRole(employee.getRole());
//		    
//	        return employeeRepository.save(existingEmployee);
//	    }

	public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {

		// Convert DTO into Entity
		Employee employee = EmployeeMapper.toEntity(employeeDTO);

		// Find the existing employee
		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));

		// Update employee details
		existingEmployee.setName(employee.getName());
		existingEmployee.setCity(employee.getCity());
		existingEmployee.setRole(employee.getRole());

		// Save updated employee
		Employee updatedEmployee = employeeRepository.save(existingEmployee);

		// Convert updated Entity into DTO
		return EmployeeMapper.toDTO(updatedEmployee);
	}

	// Delete Employee from Database

	public String deleteEmployee(Long id, Employee employee) {
		employeeRepository.deleteById(id);
		return "Employee with ID " + id + " deleted successfully.";
	}

	// fetch all Employee
//	  public List<Employee> getAllEmployees() {
//	        return employeeRepository.findAll();
//	    }

	public List<EmployeeDTO> getAllEmployee() {
		return employeeRepository.findAll().stream().map(employee -> EmployeeMapper.toDTO(employee))
				.collect(Collectors.toList());
	}

	// Fetch employee by ID
//	  public Employee getEmployeeById(Long id) {
//
//		    return employeeRepository.findById(id)
//		            .orElseThrow(() -> new ResourceNotFoundException(
//		                    "Employee not found with ID: " + id));
//		}

	public EmployeeDTO getEmployeeById(Long id) {

		return employeeRepository.findById(id).map(employee -> EmployeeMapper.toDTO(employee))
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));
	}

}
