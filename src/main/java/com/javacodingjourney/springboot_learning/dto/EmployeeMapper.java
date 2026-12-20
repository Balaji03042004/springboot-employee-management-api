package com.javacodingjourney.springboot_learning.dto;

import com.javacodingjourney.springboot_learning.model.Employee;

public class EmployeeMapper {

    // Entity to DTO
    public static EmployeeDTO toDTO(Employee employee) {

        if (employee == null) {
            return null;
        }

        EmployeeDTO employeeDTO = new EmployeeDTO();

        employeeDTO.setId(employee.getId());
        employeeDTO.setName(employee.getName());
        employeeDTO.setCity(employee.getCity());
        employeeDTO.setRole(employee.getRole());

        return employeeDTO;
    }

    // DTO to Entity
    public static Employee toEntity(EmployeeDTO employeeDTO) {

        if (employeeDTO == null) {
            return null;
        }

        Employee employee = new Employee();

        employee.setId(employeeDTO.getId());
        employee.setName(employeeDTO.getName());
        employee.setCity(employeeDTO.getCity());
        employee.setRole(employeeDTO.getRole());

        return employee;
    }
}