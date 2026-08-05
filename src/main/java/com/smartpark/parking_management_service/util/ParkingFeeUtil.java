package com.smartpark.parking_management_service.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class ParkingFeeUtil {

    private ParkingFeeUtil() {
    }

    public static BigDecimal computeTotalCost(BigDecimal totalMinutes, BigDecimal costPerMinute) {
    	
    	BigDecimal totalCost = totalMinutes.multiply(costPerMinute).setScale(2, RoundingMode.HALF_UP);
    	
        return totalCost;
    }

}
