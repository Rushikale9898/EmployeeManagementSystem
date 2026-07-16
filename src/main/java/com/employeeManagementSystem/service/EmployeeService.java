package com.employeeManagementSystem.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.employeeManagementSystem.dto.EmployeeRequest;
import com.employeeManagementSystem.dto.EmployeeResponse;

public interface EmployeeService {

	EmployeeResponse createEmployee(EmployeeRequest request);

	EmployeeResponse getEmployeeById(Long id);

	Page<EmployeeResponse> getAllEmployees(Pageable pageable);

	Page<EmployeeResponse> searchByDepartment(String department, Pageable pageable);

	Page<EmployeeResponse> searchByName(String name, Pageable pageable);

	EmployeeResponse updateEmployee(Long id, EmployeeRequest request);

	void deleteEmployee(Long id);

}
