package smartpark.parking_management_api.exception;

public class VehicleNotParkedException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	  public VehicleNotParkedException(String licensePlateNumber, String location) {
	        super("Vehicle with license plate number " + 
	        		licensePlateNumber + " is NOT parked at " + location + ".");
	  }
}
