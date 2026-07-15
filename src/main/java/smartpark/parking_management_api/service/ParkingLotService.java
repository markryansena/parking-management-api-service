package smartpark.parking_management_api.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Component;
import smartpark.parking_management_api.dto.ParkingLotDTO;
import org.springframework.beans.factory.annotation.Autowired;
import smartpark.parking_management_api.entity.ParkingLotEntity;
import smartpark.parking_management_api.mapper.ParkingLotMapper;
import smartpark.parking_management_api.constant.ParkingLotStatus;
import smartpark.parking_management_api.dto.ParkingLotOccupancyDTO;
import smartpark.parking_management_api.repository.IParkingLotRepository;
import smartpark.parking_management_api.exception.ParkingLotNotFoundException;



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
	
}
