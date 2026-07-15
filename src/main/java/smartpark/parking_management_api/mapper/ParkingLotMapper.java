package smartpark.parking_management_api.mapper;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;
import smartpark.parking_management_api.dto.ParkingLotDTO;
import smartpark.parking_management_api.entity.ParkingLotEntity;

@Component
public class ParkingLotMapper {
	
	public ParkingLotMapper() {}	
	
	public ParkingLotDTO toDTO (ParkingLotEntity entity) {
		if (entity == null) {
			return null;
		}
		
		ParkingLotDTO dto = new ParkingLotDTO();
		dto.setLotId(entity.getLotId());
		dto.setLocation(entity.getLocation());
		dto.setCapacity(entity.getCapacity());
		dto.setCapacity(entity.getCapacity());
		dto.setOccupiedSpaces(entity.getOccupiedSpaces());
		dto.setCostPerMinute(entity.getCostPerMinute());
		dto.setLastUpdate(entity.getLastUpdate());
		return dto;
	}
	
	
	public List<ParkingLotDTO> toListDTO (List<ParkingLotEntity> entityList){
		if (entityList == null) {
			return null;
		}
		
		return entityList.stream()
				.map(this::toDTO)
				.collect(Collectors.toList());
	}
	
}
