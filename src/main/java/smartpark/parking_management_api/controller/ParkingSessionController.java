package smartpark.parking_management_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import smartpark.parking_management_api.dto.request.ParkingSessionRequestDTO;
import smartpark.parking_management_api.dto.response.ParkingSessionResponseDTO;
import smartpark.parking_management_api.service.ParkingSessionService;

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
}
