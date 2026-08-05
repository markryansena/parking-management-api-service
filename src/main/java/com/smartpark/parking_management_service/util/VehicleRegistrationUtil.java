package com.smartpark.parking_management_service.util;

public final class VehicleRegistrationUtil {
	private VehicleRegistrationUtil() {}

    /**
     * Validates that the license plate contains only
     * letters, numbers, and dashes.
     *
     * Examples of valid values:
     * ABC123
     * ABC-123
     * 123-XYZ
     */
    public static boolean isLicensePlateValidFormat(String licensePlate) {

        if (licensePlate == null || licensePlate.isBlank()) {
            return false;
        }

        return licensePlate.matches("^[A-Za-z0-9-]+$");
    }
}
