package com.smartpark.parking_management_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartpark.parking_management_service.dto.request.ParkingSessionRequestDTO;
import com.smartpark.parking_management_service.dto.response.ParkedVehicleDTO;
import com.smartpark.parking_management_service.dto.response.ParkingSessionResponseDTO;
import com.smartpark.parking_management_service.service.ParkingSessionService;

@RestController
@RequestMapping("/smartpark/parking-session")
public class ParkingSessionController {
	
	@Autowired
	ParkingSessionService parkingSessionService;
	
	
	@GetMapping("/all")
	public ResponseEntity<List<ParkingSessionResponseDTO>> getAllParkedVehicles(){
		return ResponseEntity.ok(parkingSessionService.findAll());
	}
	
	@PostMapping("/entrance")
	public ResponseEntity<ParkingSessionResponseDTO> vehicleParkEntrance(@RequestBody ParkingSessionRequestDTO request) {
		
	        ParkingSessionResponseDTO response =
	                parkingSessionService.saveParkEntrance(request);

	        return ResponseEntity.status(HttpStatus.CREATED)
	                .body(response);
	    }
	
	@PostMapping("/exit")
	public ResponseEntity<ParkingSessionResponseDTO> vehicleParkExit(@RequestBody ParkingSessionRequestDTO request) {
		
	        ParkingSessionResponseDTO response =
	                parkingSessionService.saveParkExit(request);

	        return ResponseEntity.status(HttpStatus.CREATED)
	                .body(response);
	    }
	
	
	@GetMapping("/{lotId}/vehicles") //get all vehicles parked in a lot
	public ResponseEntity<List<ParkedVehicleDTO>> getOccupancy(@PathVariable String lotId) {
				
		List<ParkedVehicleDTO> response = parkingSessionService.getVehiclesInParkingLot(lotId);
		
	    return ResponseEntity.status(HttpStatus.OK)
	    		.body(response);
	}
	
	
}
