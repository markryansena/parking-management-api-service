package com.smartpark.parking_management_service.service;

import java.sql.Timestamp;
import java.util.List;
import org.springframework.stereotype.Service;

import com.smartpark.parking_management_service.constant.ParkingLotStatus;
import com.smartpark.parking_management_service.dto.ParkingLotDTO;
import com.smartpark.parking_management_service.dto.ParkingLotOccupancyDTO;
import com.smartpark.parking_management_service.entity.ParkingLotEntity;
import com.smartpark.parking_management_service.exception.ParkingLotNotFoundException;
import com.smartpark.parking_management_service.mapper.ParkingLotMapper;
import com.smartpark.parking_management_service.repository.IParkingLotRepository;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;



@Service
@Component
public class ParkingLotService {
	
	@Autowired
	private IParkingLotRepository parkingLotRepository;
	
	@Autowired
	private ParkingLotMapper parkingLotMapper;
	
	public List<ParkingLotDTO> findAll(){
		return parkingLotMapper.toListDTO(parkingLotRepository.findAll());
	}
	
	public ParkingLotOccupancyDTO viewOccupancy(String lotId) {
		ParkingLotEntity parkingLot = parkingLotRepository.findById(lotId)
	            .orElseThrow(() -> new ParkingLotNotFoundException(lotId));
		
		 ParkingLotOccupancyDTO dto = new ParkingLotOccupancyDTO();
		 
		 dto.setParkingLocation(parkingLot.getLocation());
		 
		 int available = parkingLot.getCapacity() - parkingLot.getOccupiedSpaces();
		 dto.setAvailableParking(available);
		 
		 ParkingLotStatus status = null;
		 if (available == 0) status = ParkingLotStatus.FULL_PARKING;
		 if (available > 0) status = ParkingLotStatus.AVAILABLE;
		 
		 dto.setStatus(status.getValue());
		 		 
		 return dto;
	}
	
	public ParkingLotDTO save(ParkingLotDTO dto) {
		
		ParkingLotEntity entity = parkingLotMapper.toEntity(dto);
				
		return parkingLotMapper.toDTO(parkingLotRepository.save(entity));	
	}
		
	
}
