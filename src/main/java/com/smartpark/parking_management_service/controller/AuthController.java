package com.smartpark.parking_management_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartpark.parking_management_service.dto.request.LoginRequestDTO;
import com.smartpark.parking_management_service.dto.response.LoginResponseDTO;
import com.smartpark.parking_management_service.security.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtService jwtService;
	
	/*
	public AuthController(
	        AuthenticationManager authenticationManager,
	        JwtService jwtService) {

	    this.authenticationManager = authenticationManager;
	    this.jwtService = jwtService;
	}*/
	
	@PostMapping("/login")
	public LoginResponseDTO login(@RequestBody LoginRequestDTO request) {

	    authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword())
	    );

	    String token = jwtService.generateToken(request.getUsername());

	    return new LoginResponseDTO(token);

	}

}
