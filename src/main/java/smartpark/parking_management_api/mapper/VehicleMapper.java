package smartpark.parking_management_api.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import smartpark.parking_management_api.dto.VehicleDTO;
import smartpark.parking_management_api.entity.VehicleEntity;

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
		dto.setVehicleTypeId(entity.getVehicleTypeId());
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
	
}
