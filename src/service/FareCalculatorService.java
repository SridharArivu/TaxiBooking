package service;

import enumeration.LocationEnum;

import java.math.BigDecimal;

import static utils.Constants.*;
public class FareCalculatorService {

    private static FareCalculatorService INSTANCE = null;

    private FareCalculatorService(){}

    public static FareCalculatorService getInstance(){
        if(INSTANCE == null){
            INSTANCE = new FareCalculatorService();
        }
        return INSTANCE;
    }

    public BigDecimal calculateFare(LocationEnum pickupPoint, LocationEnum dropPoint){

        Long distance = Math.abs(pickupPoint.getPoint() - dropPoint.getPoint()) * DISTANCE_BETWEEN_TWO_POINTS;

        return BASE_AMOUNT.add(
                BigDecimal.valueOf(distance - BASE_KM)
                        .multiply(RECURRING_AMOUNT_PER_KM)
                        .max(BigDecimal.ZERO)
        );
    }

}
