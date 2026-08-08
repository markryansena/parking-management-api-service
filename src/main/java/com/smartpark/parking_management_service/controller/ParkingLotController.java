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

import com.smartpark.parking_management_service.dto.ParkingLotDTO;
import com.smartpark.parking_management_service.dto.ParkingLotOccupancyDTO;
import com.smartpark.parking_management_service.dto.VehicleDTO;
import com.smartpark.parking_management_service.service.ParkingLotService;

@RestController
@RequestMapping("/smartpark/parkinglot")
public class ParkingLotController {
	
	@Autowired
	ParkingLotService parkingLotService;
	
	@GetMapping ("/all") //get ALL parking lots		
	public ResponseEntity<List<ParkingLotDTO>> getAllActorList() {
		return ResponseEntity.ok(parkingLotService.findAll());
	}
	
	@GetMapping("/{lotId}/occupancy") //get available parking space by parking lot ID
	public ResponseEntity<ParkingLotOccupancyDTO> getOccupancy(
	        @PathVariable String lotId) {

	    return ResponseEntity.ok(parkingLotService.viewOccupancy(lotId));
	}
	
	@PostMapping("/register")
	public ResponseEntity<ParkingLotDTO> registerVehicle(@RequestBody ParkingLotDTO parkingLotDTO){
		
		ParkingLotDTO registeredParkingLotDTO = parkingLotService.save(parkingLotDTO);
		
		return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(registeredParkingLotDTO);
		
	}
	
	
	
}
