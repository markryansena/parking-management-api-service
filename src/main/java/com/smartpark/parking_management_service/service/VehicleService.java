package com.smartpark.parking_management_service.service;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.smartpark.parking_management_service.dto.VehicleDTO;
import com.smartpark.parking_management_service.entity.VehicleEntity;
import com.smartpark.parking_management_service.entity.VehicleTypeEntity;
import com.smartpark.parking_management_service.exception.LicensePlateFormatException;
import com.smartpark.parking_management_service.exception.VehicleAlreadyRegisteredException;
import com.smartpark.parking_management_service.exception.VehicleTypeNotFoundException;
import com.smartpark.parking_management_service.mapper.VehicleMapper;
import com.smartpark.parking_management_service.repository.IVehicleRepository;
import com.smartpark.parking_management_service.repository.IVehicleTypeRepository;
import com.smartpark.parking_management_service.util.VehicleRegistrationUtil;

@Service
@Component
public class VehicleService {
	
	@Autowired
	private IVehicleRepository vehicleRepository;
	
	@Autowired
	private VehicleMapper vehicleMapper;
	
	@Autowired
	private IVehicleTypeRepository vehicleTypeRepository;
	
	public VehicleService() {	
	}
	
	public List<VehicleDTO> findAll(){
		
		return vehicleMapper.toListDTO(vehicleRepository.findAll());

	}
	
	public VehicleDTO save(VehicleDTO dto) {
		
		if(!VehicleRegistrationUtil.isLicensePlateValidFormat(dto.getLicensePlate())) {
			throw new LicensePlateFormatException(dto.getLicensePlate());
		}
		
		if (isVehicleRegistered(dto.getLicensePlate())) {
			throw new VehicleAlreadyRegisteredException(dto.getLicensePlate());						
		}
		
		VehicleTypeEntity vehicleType = vehicleTypeRepository
		        .findById(dto.getVehicleTypeId())
		        .orElseThrow(() -> new VehicleTypeNotFoundException(dto.getVehicleTypeId()));
		
		VehicleEntity savedEntity = vehicleMapper.toEntity(dto);
		savedEntity.setVehicle(vehicleType);
		savedEntity.setLastUpdate(new Timestamp(System.currentTimeMillis()));
				
		return vehicleMapper.toDTO(vehicleRepository.save(savedEntity));
		
	}
	
	private boolean isVehicleRegistered(String licensePlateNumber) {		
		return vehicleRepository.existsByLicensePlateIgnoreCase(licensePlateNumber);
	}	

}
