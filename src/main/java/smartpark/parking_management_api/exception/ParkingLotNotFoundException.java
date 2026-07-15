package smartpark.parking_management_api.exception;

public class ParkingLotNotFoundException extends RuntimeException{
	
	private static final long serialVersionUID = 1L;

	public ParkingLotNotFoundException(String lotId) {
		super("Parking Lot not found.");
	}
	 

}
