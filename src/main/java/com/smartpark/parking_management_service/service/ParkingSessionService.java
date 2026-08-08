package com.smartpark.parking_management_service.service;

import java.util.List;
import java.sql.Timestamp;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import com.smartpark.parking_management_service.util.ParkingFeeUtil;
import com.smartpark.parking_management_service.util.ParkingTimeUtil;
import com.smartpark.parking_management_service.entity.VehicleEntity;
import com.smartpark.parking_management_service.entity.ParkingLotEntity;
import com.smartpark.parking_management_service.entity.ParkingSessionEntity;
import com.smartpark.parking_management_service.mapper.ParkingSessionMapper;
import com.smartpark.parking_management_service.constant.ParkingSessionStatus;
import com.smartpark.parking_management_service.dto.response.ParkedVehicleDTO;
import com.smartpark.parking_management_service.repository.IVehicleRepository;
import com.smartpark.parking_management_service.repository.IParkingLotRepository;
import com.smartpark.parking_management_service.entity.ParkingSessionStatusEntity;
import com.smartpark.parking_management_service.exception.ParkingLotFullException;
import com.smartpark.parking_management_service.exception.VehicleNotFoundException;
import com.smartpark.parking_management_service.exception.VehicleNotParkedException;
import com.smartpark.parking_management_service.dto.request.ParkingSessionRequestDTO;
import com.smartpark.parking_management_service.repository.IParkingSessionRepository;
import com.smartpark.parking_management_service.exception.ParkingLotNotFoundException;
import com.smartpark.parking_management_service.dto.response.ParkingSessionResponseDTO;
import com.smartpark.parking_management_service.exception.VehicleAlreadyParkedException;
import com.smartpark.parking_management_service.repository.IParkingSessionStatusRepository;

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
	
	public List<ParkedVehicleDTO> getVehiclesInParkingLot(String lotId) {

	    List<ParkingSessionEntity> sessions =
	            parkingSessionRepository.findByParkingLot_LotIdAndExitTimeIsNull(lotId);

	    return sessions.stream()
	            .map(session -> {

	                VehicleEntity vehicle = session.getVehicle();

	                ParkedVehicleDTO dto = new ParkedVehicleDTO();

	                dto.setLicensePlateNumber(vehicle.getLicensePlate());
	                dto.setOwnerName(vehicle.getOwnerFirstName() + " " + vehicle.getOwnerLastName());
	                dto.setVehicleType(vehicle.getVehicle().getVehicleType());
	                dto.setParkingLocation(session.getParkingLot().getLocation());
	                dto.setEntryTime(session.getEntryTime());

	                return dto;

	            }).toList();
	}
}
