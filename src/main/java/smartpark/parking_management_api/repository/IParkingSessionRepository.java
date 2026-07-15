package smartpark.parking_management_api.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import smartpark.parking_management_api.entity.VehicleEntity;
import smartpark.parking_management_api.entity.ParkingSessionEntity;

public interface IParkingSessionRepository extends JpaRepository <ParkingSessionEntity, Integer>{
		
	boolean existsByVehicleAndExitTimeIsNull(VehicleEntity vehicle);
	
	Optional<ParkingSessionEntity> findByVehicleAndExitTimeIsNull(VehicleEntity vehicle);
}
