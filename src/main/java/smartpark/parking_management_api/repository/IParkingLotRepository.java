package smartpark.parking_management_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import smartpark.parking_management_api.entity.ParkingLotEntity;


public interface IParkingLotRepository extends JpaRepository<ParkingLotEntity, String>{

}
