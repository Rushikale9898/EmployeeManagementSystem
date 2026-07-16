package com.employeeManagementSystem.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.employeeManagementSystem.dto.JwtResponse;
import com.employeeManagementSystem.dto.LoginRequest;
import com.employeeManagementSystem.dto.RegisterRequest;
import com.employeeManagementSystem.entity.User;
import com.employeeManagementSystem.enums.Role;
import com.employeeManagementSystem.exception.DuplicateResourceException;
import com.employeeManagementSystem.repository.UserRepository;
import com.employeeManagementSystem.security.JwtUtils;
import com.employeeManagementSystem.security.UserDetailsImpl;
import com.employeeManagementSystem.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

	private final AuthenticationManager authenticationManager;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtils jwtUtils;

	@Override
	public JwtResponse login(LoginRequest request) {
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

		SecurityContextHolder.getContext().setAuthentication(authentication);
		String jwt = jwtUtils.generateJwtToken(authentication);

		UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
		String role = userDetails.getAuthorities().iterator().next().getAuthority();

		return JwtResponse.builder().token(jwt).id(userDetails.getId()).username(userDetails.getUsername())
				.email(userDetails.getEmail()).role(role).build();
	}

	@Override
	public void register(RegisterRequest request) {
		if (userRepository.existsByUsername(request.getUsername())) {
			throw new DuplicateResourceException("Username is already taken: " + request.getUsername());
		}
		if (userRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("Email is already registered: " + request.getEmail());
		}

		User user = User.builder().username(request.getUsername()).email(request.getEmail())
				.password(passwordEncoder.encode(request.getPassword())).role(Role.ROLE_USER).build();

		userRepository.save(user);
	}
}
