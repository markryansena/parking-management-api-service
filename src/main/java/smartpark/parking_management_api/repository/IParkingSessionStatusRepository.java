package smartpark.parking_management_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import smartpark.parking_management_api.entity.ParkingSessionStatusEntity;

public interface IParkingSessionStatusRepository extends JpaRepository<ParkingSessionStatusEntity, Integer>{
		
}
