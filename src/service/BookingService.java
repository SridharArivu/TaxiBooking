package service;

import entity.Booking;
import entity.Taxi;
import entity.TaxiBooking;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookingService {

    private static Long bookingId = 1L;
    private static Long customerId = 1L;
    private static BookingService INSTANCE = null;
    Map<String, List<Booking>> bookings = new HashMap<>();

    public List<TaxiBooking> getBookingsByTaxi(String taxiNumber){
        return bookings.computeIfAbsent(taxiNumber, k -> new ArrayList<>()).stream().map(booking -> (TaxiBooking) booking).toList();
    }

    private BookingService(){}

    public static BookingService getInstance(){
        if(INSTANCE == null){
            INSTANCE = new BookingService();
        }
        return INSTANCE;
    }

    public void createBooking(Taxi taxi, LocalTime pickupTime, LocalTime dropTime, String pickupPoint, String dropPoint, BigDecimal amount){
        taxi.setTotalEarning(taxi.getTotalEarning().add(amount));
        taxi.setCurrentPoint(dropPoint);

        Booking newBooking = new TaxiBooking(
                bookingId++,
                customerId++,
                taxi,
                pickupTime,
                dropTime,
                pickupPoint,
                dropPoint,
                amount
        );
        bookings.computeIfAbsent(taxi.getTaxiNumber(), k -> new ArrayList<>()).add(newBooking);
    }
}
