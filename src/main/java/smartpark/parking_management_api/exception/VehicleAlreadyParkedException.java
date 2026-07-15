package smartpark.parking_management_api.exception;

public class VehicleAlreadyParkedException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	  public VehicleAlreadyParkedException(String licensePlateNumber, String location) {
	        super("Vehicle with license plate number " + 
	        		licensePlateNumber + " already parked at " + location + ".");
	  }
}
