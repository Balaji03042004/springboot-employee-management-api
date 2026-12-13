package com.javacodingjourney.springboot_learning.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="employees")
public class Employee {
    
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message ="Employee Name is Required.")
	@Size(max=50,message="Employee name should not exceed 50 characters")
	private String name;
	@NotBlank(message = "Employee city is required")
	@Size(max = 50, message = "Employee city should not exceed 50 characters")
	private String city;
	@Size(max = 50, message = "Employee role should not exceed 50 characters")
	@NotBlank(message = "Employee role is required")
	private String role;
	
	public Employee()
	{
	}
	
	
	public long getId()
	{
		return id;
	}
	public void setId(Long id)
	{
		this.id=id;
	}
	public String getName()
	{
		return name;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	public String getCity()
	{
		return city;
	}
	
	public void setCity(String city)
	{
		this.city=city;
	}
	
	public String getRole()
	{
		return role;
	}
	
	public void setRole(String role)
	{
		this.role=role;
	}
	
}
