package com.smartpark.parking_management_service.mapper;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import com.smartpark.parking_management_service.dto.ParkingSessionDTO;
import com.smartpark.parking_management_service.dto.response.ParkingSessionResponseDTO;
import com.smartpark.parking_management_service.entity.ParkingSessionEntity;


@Component
public class ParkingSessionMapper {
	
	public ParkingSessionMapper() {}
	
	public ParkingSessionResponseDTO toResponseDTO (ParkingSessionEntity entity) {
		if (entity == null) {
			return null;
		}
		ParkingSessionResponseDTO  dto = new ParkingSessionResponseDTO();		
		
		dto.setParkingLocation(entity.getParkingLot().getLocation());
		dto.setLicensePlateNumber(entity.getVehicle().getLicensePlate());		
		dto.setEntryTime(entity.getEntryTime());
		dto.setExitTime(entity.getExitTime());
		dto.setTotalMinutes(entity.getTotalMinutes());
		dto.setTotalCost(entity.getTotalCost());
		dto.setStatus(entity.getParkingSessionStatus().getStatusDesc());
		
		return dto;
		
	}
	
	public List<ParkingSessionResponseDTO> toResponseListDTO (List<ParkingSessionEntity> list){
		if (list == null) {
			return null;
		}
		
		return list.stream()
				.map(this::toResponseDTO)
				.collect(Collectors.toList());
	}
	
}
