package com.employeeManagementSystem.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.employeeManagementSystem.dto.EmployeeRequest;
import com.employeeManagementSystem.dto.EmployeeResponse;
import com.employeeManagementSystem.entity.Employee;
import com.employeeManagementSystem.exception.DuplicateResourceException;
import com.employeeManagementSystem.exception.ResourceNotFoundException;
import com.employeeManagementSystem.repository.EmployeeRepository;
import com.employeeManagementSystem.service.impl.EmployeeServiceImpl;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

	@Mock
	private EmployeeRepository employeeRepository;

	@InjectMocks
	private EmployeeServiceImpl employeeService;

	private Employee employee;
	private EmployeeRequest employeeRequest;

	@BeforeEach
	void setUp() {
		employee = Employee.builder().id(1L).name("John Doe").email("john.doe@example.com").department("Engineering")
				.position("Software Engineer").salary(75000.0).dateOfJoining(LocalDate.of(2022, 1, 15)).build();

		employeeRequest = new EmployeeRequest("John Doe", "john.doe@example.com", "Engineering", "Software Engineer",
				75000.0, LocalDate.of(2022, 1, 15));
	}

	@Test
	void createEmployee_shouldSaveAndReturnEmployee_whenEmailIsUnique() {
		when(employeeRepository.existsByEmail(employeeRequest.getEmail())).thenReturn(false);
		when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

		EmployeeResponse response = employeeService.createEmployee(employeeRequest);

		assertThat(response).isNotNull();
		assertThat(response.getName()).isEqualTo("John Doe");
		assertThat(response.getEmail()).isEqualTo("john.doe@example.com");
		verify(employeeRepository, times(1)).save(any(Employee.class));
	}

	@Test
	void createEmployee_shouldThrowException_whenEmailAlreadyExists() {
		when(employeeRepository.existsByEmail(employeeRequest.getEmail())).thenReturn(true);

		assertThatThrownBy(() -> employeeService.createEmployee(employeeRequest))
				.isInstanceOf(DuplicateResourceException.class).hasMessageContaining("already exists");

		verify(employeeRepository, never()).save(any(Employee.class));
	}

	@Test
	void getEmployeeById_shouldReturnEmployee_whenFound() {
		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

		EmployeeResponse response = employeeService.getEmployeeById(1L);

		assertThat(response.getId()).isEqualTo(1L);
		assertThat(response.getName()).isEqualTo("John Doe");
	}

	@Test
	void getEmployeeById_shouldThrowException_whenNotFound() {
		when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> employeeService.getEmployeeById(99L)).isInstanceOf(ResourceNotFoundException.class)
				.hasMessageContaining("99");
	}

	@Test
	void getAllEmployees_shouldReturnPagedResults() {
		Pageable pageable = PageRequest.of(0, 10);
		Page<Employee> page = new PageImpl<>(List.of(employee), pageable, 1);
		when(employeeRepository.findAll(pageable)).thenReturn(page);

		Page<EmployeeResponse> result = employeeService.getAllEmployees(pageable);

		assertThat(result.getTotalElements()).isEqualTo(1);
		assertThat(result.getContent().get(0).getName()).isEqualTo("John Doe");
	}

	@Test
	void updateEmployee_shouldUpdateFields_whenEmployeeExists() {
		EmployeeRequest updateRequest = new EmployeeRequest("John Updated", "john.doe@example.com", "Engineering",
				"Senior Software Engineer", 95000.0, LocalDate.of(2022, 1, 15));

		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
		when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

		EmployeeResponse response = employeeService.updateEmployee(1L, updateRequest);

		assertThat(response).isNotNull();
		verify(employeeRepository, times(1)).save(any(Employee.class));
	}

	@Test
	void updateEmployee_shouldThrowException_whenEmployeeNotFound() {
		when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> employeeService.updateEmployee(99L, employeeRequest))
				.isInstanceOf(ResourceNotFoundException.class);
	}

	@Test
	void deleteEmployee_shouldDelete_whenEmployeeExists() {
		when(employeeRepository.existsById(1L)).thenReturn(true);
		doNothing().when(employeeRepository).deleteById(1L);

		employeeService.deleteEmployee(1L);

		verify(employeeRepository, times(1)).deleteById(1L);
	}

	@Test
	void deleteEmployee_shouldThrowException_whenEmployeeNotFound() {
		when(employeeRepository.existsById(99L)).thenReturn(false);

		assertThatThrownBy(() -> employeeService.deleteEmployee(99L)).isInstanceOf(ResourceNotFoundException.class);

		verify(employeeRepository, never()).deleteById(99L);
	}
}
