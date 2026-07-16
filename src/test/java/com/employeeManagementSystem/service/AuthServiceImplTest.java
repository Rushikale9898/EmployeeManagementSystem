package com.employeeManagementSystem.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.employeeManagementSystem.dto.JwtResponse;
import com.employeeManagementSystem.dto.LoginRequest;
import com.employeeManagementSystem.dto.RegisterRequest;
import com.employeeManagementSystem.entity.User;
import com.employeeManagementSystem.enums.Role;
import com.employeeManagementSystem.exception.DuplicateResourceException;
import com.employeeManagementSystem.repository.UserRepository;
import com.employeeManagementSystem.security.JwtUtils;
import com.employeeManagementSystem.security.UserDetailsImpl;
import com.employeeManagementSystem.service.impl.AuthServiceImpl;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

	@Mock
	private AuthenticationManager authenticationManager;

	@Mock
	private UserRepository userRepository;

	@Mock
	private PasswordEncoder passwordEncoder;

	@Mock
	private JwtUtils jwtUtils;

	@Mock
	private Authentication authentication;

	@InjectMocks
	private AuthServiceImpl authService;

	private RegisterRequest registerRequest;

	@BeforeEach
	void setUp() {
		registerRequest = new RegisterRequest("johndoe", "john@example.com", "password123");
	}

	@Test
	void register_shouldSaveUser_whenUsernameAndEmailAreUnique() {
		when(userRepository.existsByUsername("johndoe")).thenReturn(false);
		when(userRepository.existsByEmail("john@example.com")).thenReturn(false);
		when(passwordEncoder.encode("password123")).thenReturn("hashedPassword");

		authService.register(registerRequest);

		verify(userRepository, times(1)).save(any(User.class));
	}

	@Test
	void register_shouldThrowException_whenUsernameAlreadyExists() {
		when(userRepository.existsByUsername("johndoe")).thenReturn(true);

		assertThatThrownBy(() -> authService.register(registerRequest)).isInstanceOf(DuplicateResourceException.class)
				.hasMessageContaining("Username");

		verify(userRepository, never()).save(any(User.class));
	}

	@Test
	void register_shouldThrowException_whenEmailAlreadyExists() {
		when(userRepository.existsByUsername("johndoe")).thenReturn(false);
		when(userRepository.existsByEmail("john@example.com")).thenReturn(true);

		assertThatThrownBy(() -> authService.register(registerRequest)).isInstanceOf(DuplicateResourceException.class)
				.hasMessageContaining("Email");

		verify(userRepository, never()).save(any(User.class));
	}

	@Test
	void login_shouldReturnJwtResponse_whenCredentialsAreValid() {
		LoginRequest loginRequest = new LoginRequest("johndoe", "password123");

		UserDetailsImpl userDetails = new UserDetailsImpl(1L, "johndoe", "john@example.com", "hashedPassword",
				List.of(new SimpleGrantedAuthority(Role.ROLE_USER.name())));

		when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
				.thenReturn(authentication);
		when(authentication.getPrincipal()).thenReturn(userDetails);
		when(jwtUtils.generateJwtToken(authentication)).thenReturn("fake-jwt-token");

		JwtResponse response = authService.login(loginRequest);

		assertThat(response.getToken()).isEqualTo("fake-jwt-token");
		assertThat(response.getUsername()).isEqualTo("johndoe");
		assertThat(response.getRole()).isEqualTo("ROLE_USER");
	}
}