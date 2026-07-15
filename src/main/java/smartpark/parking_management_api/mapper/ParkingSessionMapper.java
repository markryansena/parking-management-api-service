package smartpark.parking_management_api.mapper;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;
import smartpark.parking_management_api.entity.ParkingSessionEntity;
import smartpark.parking_management_api.dto.response.ParkingSessionResponseDTO;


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
	
	public List<ParkingSessionResponseDTO> toResponseListDTO (List<ParkingSessionEntity> entityList){
		if (entityList == null) {
			return null;
		}
		
		return entityList.stream()
				.map(this::toResponseDTO)
				.collect(Collectors.toList());
	}
	
}
