package smartpark.parking_management_api.exception;

public class ParkingLotFullException extends RuntimeException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ParkingLotFullException(String location) {
		super("Parking lot: " + location + " already FULL.");
		
	}
}
