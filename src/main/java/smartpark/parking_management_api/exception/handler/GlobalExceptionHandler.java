package smartpark.parking_management_api.exception.handler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import smartpark.parking_management_api.exception.InvalidCredentialsException;
import smartpark.parking_management_api.exception.LicensePlateFormatException;
import smartpark.parking_management_api.exception.ParkingLotFullException;
import smartpark.parking_management_api.exception.ParkingLotNotFoundException;
import smartpark.parking_management_api.exception.VehicleAlreadyParkedException;
import smartpark.parking_management_api.exception.VehicleAlreadyRegisteredException;
import smartpark.parking_management_api.exception.VehicleNotFoundException;
import smartpark.parking_management_api.exception.VehicleNotParkedException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(LicensePlateFormatException.class)
    public ResponseEntity<Map<String, String>> handleVehicleLicensPlateNumberFormat(
    		LicensePlateFormatException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("result", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(response);
    }
	
	@ExceptionHandler(ParkingLotFullException.class)
    public ResponseEntity<Map<String, String>> handleParkingLotFull(
    		ParkingLotFullException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("result", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(response);
    }
	
	@ExceptionHandler(ParkingLotNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleParkingLotNotFound(
    		ParkingLotNotFoundException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("result", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(response);
    }
	
	@ExceptionHandler(VehicleAlreadyParkedException.class)
    public ResponseEntity<Map<String, String>> handleVehicleAlreadyParked(
    		VehicleAlreadyParkedException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("result", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(response);
    }
	
	@ExceptionHandler(VehicleAlreadyRegisteredException.class)
    public ResponseEntity<Map<String, String>> handleVehicleAlreadyRegistered(
    		VehicleAlreadyRegisteredException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("result", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(response);
    }
		
	@ExceptionHandler(VehicleNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleVehicleNotFound(
    		VehicleNotFoundException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("result", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(response);
    }
	
	@ExceptionHandler(VehicleNotParkedException.class)
    public ResponseEntity<Map<String, String>> handleVehicleNotParked(
    		VehicleNotParkedException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("result", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(response);
    }
	
		
	@ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<Map<String, String>> handleInvalidCredentials(
    		InvalidCredentialsException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("result", ex.getMessage());

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                             .body(response);
    }
	
	
}
