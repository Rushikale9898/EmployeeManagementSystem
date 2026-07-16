package com.employeeManagementSystem.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {

	private Long id;
	private String name;
	private String email;
	private String department;
	private String position;
	private Double salary;
	private LocalDate dateOfJoining;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
