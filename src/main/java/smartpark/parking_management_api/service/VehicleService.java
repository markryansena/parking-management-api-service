package smartpark.parking_management_api.service;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import smartpark.parking_management_api.dto.VehicleDTO;
import smartpark.parking_management_api.entity.VehicleEntity;
import smartpark.parking_management_api.exception.LicensePlateFormatException;
import smartpark.parking_management_api.exception.VehicleAlreadyRegisteredException;
import smartpark.parking_management_api.mapper.VehicleMapper;
import smartpark.parking_management_api.repository.IVehicleRepository;
import smartpark.parking_management_api.util.VehicleRegistrationUtil;

@Service
@Component
public class VehicleService {
	
	@Autowired
	private IVehicleRepository vehicleRepository;
	
	@Autowired
	private VehicleMapper vehicleMapper;
	
	public VehicleService() {
		// TODO Auto-generated constructor stub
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
		
		VehicleEntity savedEntity = new VehicleEntity();		
		savedEntity.setVehicleTypeId(dto.getVehicleTypeId());
		savedEntity.setLicensePlate(dto.getLicensePlate());
		savedEntity.setOwnerFirstName(dto.getOwnerFirstName());
		savedEntity.setOwnerLastName(dto.getOwnerLastName());
		savedEntity.setLastUpdate(new Timestamp(System.currentTimeMillis()));
		
		return vehicleMapper.toDTO(vehicleRepository.save(savedEntity));
		
	}
	
	private boolean isVehicleRegistered(String licensePlateNumber) {		
		return vehicleRepository.existsByLicensePlateIgnoreCase(licensePlateNumber);
	}	

}
