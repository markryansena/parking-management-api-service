package com.smartpark.parking_management_service;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.smartpark.parking_management_service.security.JwtService;

//import com.smartpark.parking_management_service.security.JwtService;

@SpringBootApplication
public class ParkingManagementApiServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ParkingManagementApiServiceApplication.class, args);
	}
	
	@Bean
	CommandLineRunner testValues(JwtService jwtService) {
	    return args -> {

	        String token = jwtService.generateToken("admin");
	        //SecurityPropertiesConfig config = new SecurityPropertiesConfig();
	        
	        System.out.println("--------------------------------");
	        System.out.println(token);
	        System.out.println("--------------------------------");
	        	
	        System.out.println("User name: " + jwtService.extractUsername(token));

	        System.out.println("Is token valid? " + jwtService.isTokenValid(token, "admin"));        
	        
	        //System.out.println("Security Properties Configuration in YAML:");
	        //System.out.println("User name:" _+ config. );
	       // System.out.println("--------------------------------");    	        
	    };
	}

}
