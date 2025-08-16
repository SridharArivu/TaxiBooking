package service;

import entity.Booking;
import entity.Taxi;
import entity.TaxiBooking;
import enumeration.LocationEnum;
import utils.CommonUtils;
import utils.Constants;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.*;

public class TaxiService {
    private static TaxiService INSTANCE = null;
    private static Long taxiNo = 1L;
    Map<String, Taxi> taxis = new HashMap<>();
    private final BookingService bookingService = BookingService.getInstance();

    private TaxiService(){};

    public static TaxiService getInstance(){
        if (INSTANCE == null){
            INSTANCE = new TaxiService();
        }
        return INSTANCE;
    }

    public void initializeTaxis(int noOfTaxi){
        for (int i=0; i<noOfTaxi; i++) {
            String taxiNumber = CommonUtils.getTaxiNumber(taxiNo++);
            taxis.put(
                    taxiNumber,
                    new Taxi(taxiNo, LocationEnum.getInitialPoint(), taxiNumber, BigDecimal.ZERO)
            );
        }
    }

    public List<Taxi> getAvailableTaxis(LocalTime pickupTime){
        List<Taxi> availableTaxis = new ArrayList<>();

        for (Taxi taxi: taxis.values()) {
            List<TaxiBooking> bookingList = bookingService.getBookingsByTaxi(taxi.getTaxiNumber());
            // if Taxi has zero Bookings
            if (bookingList.isEmpty()){
                availableTaxis.add(taxi);
                continue;
            }
            // if Drop Time matches Pickup Time
            Booking lastBooking = bookingList.get(bookingList.size()-1);
            if(lastBooking.getDropTime().equals(pickupTime) || lastBooking.getDropTime().isBefore(pickupTime)){
                availableTaxis.add(taxi);
            }
        }
        return availableTaxis;
    }

    public List<Taxi> getNearestTaxis(List<Taxi> availableTaxi, LocationEnum pickupPoint){
        Stack<Taxi> nearestTaxis = new Stack<>();
        long minimumDistance = Long.MAX_VALUE;

        for (Taxi taxi : availableTaxi){
            LocationEnum currentPoint = LocationEnum.fromName(taxi.getCurrentPoint());

            if(currentPoint != null){
                long distance = Math.abs(pickupPoint.getPoint() - currentPoint.getPoint());
                if(distance < minimumDistance && !nearestTaxis.isEmpty()){
                    nearestTaxis.pop();
                }
                nearestTaxis.push(taxi);
//                if(distance.equals(minimumDistance)){
//                    nearestTaxis.push(taxi);
//                }
                minimumDistance = Math.min(minimumDistance, distance);
            }
        }
        return nearestTaxis;
    }

    public List<Taxi> getLowestEarnedTaxis(List<Taxi> nearestTaxi){
        Stack<Taxi> lowestEarnedTaxis = new Stack<>();
        BigDecimal minimumEarned = BigDecimal.valueOf(Double.MAX_VALUE);

        for(Taxi taxi: nearestTaxi){
            if(taxi.getTotalEarning().compareTo(minimumEarned) < 0 && !lowestEarnedTaxis.isEmpty()){
                lowestEarnedTaxis.pop();
            }
            lowestEarnedTaxis.push(taxi);
//            if(taxi.getTotalEarning().equals(minimumEarned)){
//                lowestEarnedTaxis.push(taxi);
//            }
            minimumEarned = taxi.getTotalEarning().min(minimumEarned);
        }
        return lowestEarnedTaxis;
    }

    public List<Taxi> getAll(){
        return taxis.values().stream().toList();
    }

}
