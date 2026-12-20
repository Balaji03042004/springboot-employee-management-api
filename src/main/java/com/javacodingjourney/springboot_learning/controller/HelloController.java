package com.javacodingjourney.springboot_learning.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.javacodingjourney.springboot_learning.dto.EmployeeDTO;
import com.javacodingjourney.springboot_learning.model.Employee;
import com.javacodingjourney.springboot_learning.service.EmployeeService;


import jakarta.validation.Valid;

@RestController
public class HelloController {

	// private String Name;

	private final EmployeeService employeeService;

	// Constructor Injection
	// connect the Controller to the EmployeeService class
	public HelloController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	// here we handle all the service in the controller istelf
	@GetMapping("/hello")

//     public String sayHello(@RequestParam String name)
//     {
//    	 
//    	 return "Welcome " +name+" to Springboot Learning!.";
//     }

//	 public String sayHello(@PathVariable String name)
//	 {
//		 return "Welcome " +name+ " to Springboot Learning.";
//	 }

	public String seyHello(@RequestParam String name, @RequestParam(defaultValue = "India") String city) {
		return "Welcome " + name + " form " + city + " to Springboot Learning.";
	}

	@PostMapping("/employees")

//	 public Employee CreateEmployee(@RequestBody Employee employee)
//	 {
//		 return employee;
//	 }

//	public Employee createEmployee(@Valid @RequestBody Employee employee) {
//		return employeeService.createEmployee(employee);
//	}
//	

	public EmployeeDTO createEmployee(@Valid @RequestBody EmployeeDTO employee) {
	    return employeeService.createEmployee(employee);
	}
	
	@GetMapping("/employees/paginated")
	public Page<EmployeeDTO> getEmployees(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size,
	        @RequestParam(name = "sortBy", defaultValue = "name") String sortBy,
	        @RequestParam(name = "direction", defaultValue = "asc") String direction) {

	    return employeeService.getEmployees(page, size, sortBy, direction);
	}
	@PutMapping("/employees/{id}")

	public EmployeeDTO UpdateEmployee(@PathVariable long id, @Valid @RequestBody EmployeeDTO employeeDTO) {
		
		
		return employeeService.updateEmployee(id, employeeDTO);
		

	}

	@DeleteMapping("/employees/{id}")
	public String deleteEmployee(@PathVariable long id, @RequestBody Employee employee) {

		return employeeService.deleteEmployee(id, employee);
	}
	
	
//	@GetMapping("/employees")
//	public List<Employee> getAllEmployee() {
//	    return employeeService.getAllEmployees();
//	}

	@GetMapping("/employees")

	public List<EmployeeDTO> getAllEmployee() {
		return employeeService.getAllEmployee();
	}

//	@GetMapping("/employees/{id}")
//	public Employee getEmployeeById(@PathVariable Long id) {
//		return employeeService.getEmployeeById(id);
//	}
//    
	@GetMapping("/employees/{id}")
	public  EmployeeDTO getEmployeeById(@PathVariable Long id) {
		return employeeService.getEmployeeById(id);
	}
	
	
}
