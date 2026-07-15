package smartpark.parking_management_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import smartpark.parking_management_api.dto.ParkingLotDTO;
import smartpark.parking_management_api.dto.ParkingLotOccupancyDTO;
import smartpark.parking_management_api.service.ParkingLotService;

@RestController
@RequestMapping("/smartpark/parkinglot")
public class ParkingLotController {
	
	@Autowired
	ParkingLotService parkingLotService;
	
	@GetMapping ("/all")		
	public ResponseEntity<List<ParkingLotDTO>> getAllActorList() {
		return ResponseEntity.ok(parkingLotService.findAll());
	}
	
	@GetMapping("/{lotId}/occupancy")
	public ResponseEntity<ParkingLotOccupancyDTO> getOccupancy(
	        @PathVariable String lotId) {

	    return ResponseEntity.ok(parkingLotService.viewOccupancy(lotId));
	}
	
}
