package com.employeeManagementSystem.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.employeeManagementSystem.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	Boolean existsByEmail(String email);

	Page<Employee> findByDepartmentIgnoreCase(String department, Pageable pageable);

	Page<Employee> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
