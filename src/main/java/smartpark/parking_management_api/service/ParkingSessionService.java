package smartpark.parking_management_api.service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import smartpark.parking_management_api.constant.ParkingSessionStatus;
import smartpark.parking_management_api.dto.request.ParkingSessionRequestDTO;
import smartpark.parking_management_api.dto.response.ParkingSessionResponseDTO;
import smartpark.parking_management_api.entity.ParkingLotEntity;
import smartpark.parking_management_api.entity.ParkingSessionEntity;
import smartpark.parking_management_api.entity.ParkingSessionStatusEntity;
import smartpark.parking_management_api.entity.VehicleEntity;
import smartpark.parking_management_api.exception.ParkingLotFullException;
import smartpark.parking_management_api.exception.ParkingLotNotFoundException;
import smartpark.parking_management_api.exception.VehicleAlreadyParkedException;
import smartpark.parking_management_api.exception.VehicleNotFoundException;
import smartpark.parking_management_api.exception.VehicleNotParkedException;
import smartpark.parking_management_api.mapper.ParkingSessionMapper;
import smartpark.parking_management_api.repository.IParkingLotRepository;
import smartpark.parking_management_api.repository.IParkingSessionRepository;
import smartpark.parking_management_api.repository.IParkingSessionStatusRepository;
import smartpark.parking_management_api.repository.IVehicleRepository;
import smartpark.parking_management_api.util.ParkingFeeUtil;
import smartpark.parking_management_api.util.ParkingTimeUtil;




@Service
@Component
public class ParkingSessionService {
	
	@Autowired
	private IParkingLotRepository parkingLotRepository;

	@Autowired
	private IVehicleRepository vehicleRepository;
	
	@Autowired
	private IParkingSessionRepository parkingSessionRepository;
	
	@Autowired
	private IParkingSessionStatusRepository parkingSessionStatusRepository;
	
	@Autowired
	private ParkingSessionMapper parkingSessionMapper;	
	
	public List<ParkingSessionResponseDTO> findAll(){
		return parkingSessionMapper.toResponseListDTO(parkingSessionRepository.findAll());
	}
	
	@Transactional
	public ParkingSessionResponseDTO saveParkEntrance(ParkingSessionRequestDTO request) {
		// Find Parking Lot
		ParkingLotEntity parkingLot = parkingLotRepository.findById(request.getLotId())
	            .orElseThrow(() -> new ParkingLotNotFoundException(request.getLotId()));
		
		//check parking lot if full
		if (parkingLot.getOccupiedSpaces() >= parkingLot.getCapacity()) {
		        throw new ParkingLotFullException(parkingLot.getLocation());
		}
		
		 // Find Vehicle
	    VehicleEntity vehicle = vehicleRepository.findByLicensePlateIgnoreCase(request.getLicensePlate())
	            .orElseThrow(() ->
	                    new VehicleNotFoundException(request.getLicensePlate()));
		
	    if (parkingSessionRepository.existsByVehicleAndExitTimeIsNull(vehicle)) {
	        throw new VehicleAlreadyParkedException(vehicle.getLicensePlate(), parkingLot.getLocation());
	    }
	    
	    // Get PARKED status
	    ParkingSessionStatusEntity status = parkingSessionStatusRepository
	    		.findById(ParkingSessionStatus.PARKED.getStatusId())
	            .orElseThrow(() ->
	                    new RuntimeException("Parking status not found."));
	    
	    ParkingSessionEntity entity = new ParkingSessionEntity();
	    
	    entity.setParkingLot(parkingLot);
	    entity.setVehicle(vehicle);
	    entity.setParkingSessionStatus(status);
	    entity.setEntryTime(new Timestamp(System.currentTimeMillis()));
	    
	    ParkingSessionEntity savedEntity = parkingSessionRepository.save(entity);
	    
	    // Increase Occupancy in PARKING_LOT table
	    parkingLot.setOccupiedSpaces(parkingLot.getOccupiedSpaces() + 1);

	    parkingLotRepository.save(parkingLot);
	    
		return parkingSessionMapper.toResponseDTO(savedEntity);
	}
	
	@Transactional
	public ParkingSessionResponseDTO saveParkExit(ParkingSessionRequestDTO request) {
		
		// Find Parking Lot
		ParkingLotEntity parkingLot = parkingLotRepository.findById(request.getLotId())
			            .orElseThrow(() -> new ParkingLotNotFoundException(request.getLotId()));
		
		 // Find Vehicle
	    VehicleEntity vehicle = vehicleRepository.findByLicensePlateIgnoreCase(request.getLicensePlate())
	            .orElseThrow(() ->
	                    new VehicleNotFoundException(request.getLicensePlate()));
		
		
	    // Find Active Parking Session
	    ParkingSessionEntity session =
	            parkingSessionRepository
	                    .findByVehicleAndExitTimeIsNull(vehicle)
	                    .orElseThrow(() ->
	                            new VehicleNotParkedException(vehicle.getLicensePlate(), parkingLot.getLocation()));

			
		ParkingSessionEntity entity = new ParkingSessionEntity();
	    
		//Set and Get "default" from session
		entity.setParkingSessionId(session.getParkingSessionId());
		entity.setParkingLot(parkingLot);
		entity.setVehicle(vehicle);
		entity.setEntryTime(session.getEntryTime());
	   
	    // Exit Time
	    Timestamp exitTime = new Timestamp(System.currentTimeMillis());	    
	    entity.setExitTime(exitTime);
	    
	    //TOTAL_MINUTES
	    BigDecimal totalMinutes = ParkingTimeUtil.computeMinutes(session.getEntryTime(), exitTime);	    
	    entity.setTotalMinutes(totalMinutes);
	    
	    //TOTAL_COST
	    BigDecimal costPerMinute = session.getParkingLot().getCostPerMinute();
	    BigDecimal totalCost =   ParkingFeeUtil.computeTotalCost(totalMinutes, costPerMinute);
	    entity.setTotalCost(totalCost);
	    
	    // Get PAID_COMPLETED status
	    ParkingSessionStatusEntity status = parkingSessionStatusRepository
	    		.findById(ParkingSessionStatus.PAID_COMPLETED.getStatusId())
	            .orElseThrow(() ->
	                    new RuntimeException("Parking status not found."));
	    entity.setParkingSessionStatus(status);
	    
	    ParkingSessionEntity updatedEntity = parkingSessionRepository.save(entity);
	    
	    
	    // Decrease Occupancy in PARKING_LOT table
	    parkingLot.setOccupiedSpaces(parkingLot.getOccupiedSpaces() - 1);

	    parkingLotRepository.save(parkingLot);
	    
		return parkingSessionMapper.toResponseDTO(updatedEntity);
	}
	
	
}
