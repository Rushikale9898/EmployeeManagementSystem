package com.employeeManagementSystem.controller;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.employeeManagementSystem.dto.EmployeeRequest;
import com.employeeManagementSystem.dto.EmployeeResponse;
import com.employeeManagementSystem.dto.MessageResponse;
import com.employeeManagementSystem.dto.PagedResponse;
import com.employeeManagementSystem.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

	private final EmployeeService employeeService;

	@PostMapping
	public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest request) {
		EmployeeResponse response = employeeService.createEmployee(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long id) {
		return ResponseEntity.ok(employeeService.getEmployeeById(id));
	}

	/**
	 * List employees with pagination and sorting. Example: GET
	 * /api/employees?page=0&size=10&sortBy=name&direction=asc
	 */
	@GetMapping
	public ResponseEntity<PagedResponse<EmployeeResponse>> getAllEmployees(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "asc") String direction) {

		Pageable pageable = buildPageable(page, size, sortBy, direction);
		PagedResponse<EmployeeResponse> response = PagedResponse.of(employeeService.getAllEmployees(pageable));
		return ResponseEntity.ok(response);
	}

	@GetMapping("/search/department")
	public ResponseEntity<PagedResponse<EmployeeResponse>> searchByDepartment(@RequestParam String department,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String direction) {

		Pageable pageable = buildPageable(page, size, sortBy, direction);
		PagedResponse<EmployeeResponse> response = PagedResponse
				.of(employeeService.searchByDepartment(department, pageable));
		return ResponseEntity.ok(response);
	}

	@GetMapping("/search/name")
	public ResponseEntity<PagedResponse<EmployeeResponse>> searchByName(@RequestParam String name,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String direction) {

		Pageable pageable = buildPageable(page, size, sortBy, direction);
		PagedResponse<EmployeeResponse> response = PagedResponse.of(employeeService.searchByName(name, pageable));
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}")
	public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id,
			@Valid @RequestBody EmployeeRequest request) {
		return ResponseEntity.ok(employeeService.updateEmployee(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<MessageResponse> deleteEmployee(@PathVariable Long id) {
		employeeService.deleteEmployee(id);
		return ResponseEntity.ok(new MessageResponse("Employee deleted successfully"));
	}

	private Pageable buildPageable(int page, int size, String sortBy, String direction) {
		Sort.Direction dir = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
		return PageRequest.of(page, size, Sort.by(dir, sortBy));
	}
}