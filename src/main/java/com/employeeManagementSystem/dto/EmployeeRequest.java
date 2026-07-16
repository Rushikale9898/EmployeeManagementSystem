package com.employeeManagementSystem.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {

	@NotBlank(message = "Name is required")
	@Size(max = 100, message = "Name must not exceed 100 characters")
	private String name;

	@NotBlank(message = "Email is required")
	@Email(message = "Email should be valid")
	private String email;

	@NotBlank(message = "Department is required")
	private String department;

	@NotBlank(message = "Position is required")
	private String position;

	@NotNull(message = "Salary is required")
	@Positive(message = "Salary must be positive")
	private Double salary;

	@NotNull(message = "Date of joining is required")
	@PastOrPresent(message = "Date of joining cannot be in the future")
	private LocalDate dateOfJoining;
}
