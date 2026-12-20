package com.javacodingjourney.springboot_learning.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EmployeeDTO {
	
	private Long id;
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
     
	@NotBlank(message="Employee name is required")
	@Size(max=50 , message ="Employee name must not exceed 50 characters")
	private String name;
	@NotBlank(message="Employee city is required")
	@Size(max=50 , message ="Employee city must not exceed 50 characters")
	private String city;
	@NotBlank(message="Employee role is required")
	@Size(max=50 , message ="Employee role must not exceed 50 characters")
	private String role;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	
	public EmployeeDTO()
	{
		
	}

}
