package com.smartpark.parking_management_service.mapper;

import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.smartpark.parking_management_service.dto.VehicleDTO;
import com.smartpark.parking_management_service.entity.VehicleEntity;

@Component
public class VehicleMapper {

	public VehicleMapper() {
		// TODO Auto-generated constructor stub
	}
	
	public VehicleDTO toDTO (VehicleEntity entity) {
		if (entity == null) {
			return null;
		}
		
		VehicleDTO dto = new VehicleDTO();
		dto.setVehicleId(entity.getVehicleId());		
		dto.setVehicleTypeId(entity.getVehicle().getVehicleTypeId());
		dto.setLicensePlate(entity.getLicensePlate());
		dto.setOwnerFirstName(entity.getOwnerFirstName());
		dto.setOwnerLastName(entity.getOwnerLastName());
		dto.setLastUpdate(entity.getLastUpdate());
		return dto;
	}
	
	public List<VehicleDTO> toListDTO (List<VehicleEntity> entityList){
		if (entityList == null) {
			return null;
		}
		
		return entityList.stream()
				.map(this::toDTO)
				.collect(Collectors.toList());
	}
	
	public VehicleEntity toEntity (VehicleDTO vehicleDto) {
		
		VehicleEntity entity = new VehicleEntity();
		
		entity.setVehicleId(vehicleDto.getVehicleId());		
		entity.setLicensePlate(vehicleDto.getLicensePlate());
		entity.setOwnerFirstName(vehicleDto.getOwnerFirstName());
		entity.setOwnerLastName(vehicleDto.getOwnerLastName());
		entity.setLastUpdate(vehicleDto.getLastUpdate());		
		
		return entity;
	}
	
}
