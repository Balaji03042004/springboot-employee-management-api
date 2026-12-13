package com.javacodingjourney.springboot_learning.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.javacodingjourney.springboot_learning.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee , Long>{

}
