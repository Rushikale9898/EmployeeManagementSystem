package com.employeeManagementSystem.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.ActiveProfiles;

import com.employeeManagementSystem.entity.Employee;

@DataJpaTest
@ActiveProfiles("test")
class EmployeeRepositoryTest {

	@Autowired
	private EmployeeRepository employeeRepository;

	@BeforeEach
	void setUp() {
		employeeRepository.deleteAll();

		employeeRepository.save(Employee.builder().name("Alice Smith").email("alice@example.com")
				.department("Engineering").position("Backend Developer").salary(80000.0)
				.dateOfJoining(LocalDate.of(2021, 5, 10)).build());

		employeeRepository.save(Employee.builder().name("Bob Jones").email("bob@example.com").department("Marketing")
				.position("Marketing Lead").salary(70000.0).dateOfJoining(LocalDate.of(2020, 3, 1)).build());
	}

	@Test
	void existsByEmail_shouldReturnTrue_whenEmailExists() {
		assertThat(employeeRepository.existsByEmail("alice@example.com")).isTrue();
		assertThat(employeeRepository.existsByEmail("unknown@example.com")).isFalse();
	}

	@Test
	void findByDepartmentIgnoreCase_shouldReturnMatchingEmployees() {
		Pageable pageable = PageRequest.of(0, 10, Sort.by("name"));
		var result = employeeRepository.findByDepartmentIgnoreCase("engineering", pageable);

		assertThat(result.getTotalElements()).isEqualTo(1);
		assertThat(result.getContent().get(0).getName()).isEqualTo("Alice Smith");
	}

	@Test
	void findByNameContainingIgnoreCase_shouldReturnMatchingEmployees() {
		Pageable pageable = PageRequest.of(0, 10);
		var result = employeeRepository.findByNameContainingIgnoreCase("jones", pageable);

		assertThat(result.getTotalElements()).isEqualTo(1);
		assertThat(result.getContent().get(0).getEmail()).isEqualTo("bob@example.com");
	}

	@Test
	void findAll_shouldSupportPaginationAndSorting() {
		Pageable pageable = PageRequest.of(0, 1, Sort.by(Sort.Direction.DESC, "salary"));
		var result = employeeRepository.findAll(pageable);

		assertThat(result.getContent()).hasSize(1);
		assertThat(result.getContent().get(0).getName()).isEqualTo("Alice Smith");
		assertThat(result.getTotalElements()).isEqualTo(2);
	}
}
