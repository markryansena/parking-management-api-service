package smartpark.parking_management_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import smartpark.parking_management_api.entity.VehicleEntity;



public interface IVehicleRepository extends  JpaRepository <VehicleEntity, Integer> {
	
	/*
	@Query(value = """
		    SELECT LICENSE_PLATE
		    FROM VEHICLE
		    WHERE LOWER(LICENSE_PLATE)= :licensePlateNumber """,
		    nativeQuery = true)
		VehicleEntity searchVehicleLicensePlate(@Param("licensePlateNumber") String keyword);
	*/
	
	boolean existsByLicensePlateIgnoreCase(String licensePlate);
	
	Optional<VehicleEntity> findByLicensePlateIgnoreCase(String licensePlate);
}
