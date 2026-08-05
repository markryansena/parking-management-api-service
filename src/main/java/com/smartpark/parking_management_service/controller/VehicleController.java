package com.smartpark.parking_management_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartpark.parking_management_service.dto.VehicleDTO;
import com.smartpark.parking_management_service.service.VehicleService;

@RestController
@RequestMapping("/smartpark/vehicle")
public class VehicleController {
	
	@Autowired
	VehicleService vehicleService;
	
	@GetMapping ("/all")		
	public ResponseEntity<List<VehicleDTO>> getAllActorList() {
		return ResponseEntity.ok(vehicleService.findAll());
	}
	
	@PostMapping("/register")
	public ResponseEntity<VehicleDTO> registerVehicle(@RequestBody VehicleDTO vehicleDTO){
		
		VehicleDTO registeredVehicleDTO = vehicleService.save(vehicleDTO);
		
		return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(registeredVehicleDTO);
		
	}
	

}
