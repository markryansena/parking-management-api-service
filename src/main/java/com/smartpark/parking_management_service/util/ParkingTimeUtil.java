package com.smartpark.parking_management_service.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;

public final class ParkingTimeUtil {

    private ParkingTimeUtil() {
    }

    public static BigDecimal computeMinutes(Timestamp entryTime, Timestamp exitTime) {

        long milliseconds = exitTime.getTime() - entryTime.getTime();

        return BigDecimal.valueOf(milliseconds)
                .divide(BigDecimal.valueOf(60000), 2,
                        RoundingMode.HALF_UP);
    }

}
