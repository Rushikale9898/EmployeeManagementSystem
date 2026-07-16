package com.employeeManagementSystem.service;

import com.employeeManagementSystem.dto.JwtResponse;
import com.employeeManagementSystem.dto.LoginRequest;
import com.employeeManagementSystem.dto.RegisterRequest;

public interface AuthService {

	JwtResponse login(LoginRequest request);

	void register(RegisterRequest request);
}