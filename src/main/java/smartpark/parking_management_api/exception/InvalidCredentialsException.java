package smartpark.parking_management_api.exception;

public class InvalidCredentialsException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	
	  public InvalidCredentialsException() {
	        super("Invalid username or password.");
	  }
}
