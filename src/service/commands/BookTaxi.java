package service.commands;

import config.LoggerConfig;
import entity.Taxi;
import enumeration.CommandEnum;
import enumeration.LocationEnum;
import service.BookingService;
import service.FareCalculatorService;
import service.TaxiService;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;

import static utils.CommonUtils.validateIsEmpty;
import static utils.Constants.ZERO;


public class BookTaxi implements Command{

    static final Logger log = LoggerConfig.getLogger(BookTaxi.class.getName());

    static Scanner sc = new Scanner(System.in);

    private final TaxiService taxiService = TaxiService.getInstance();
    private final BookingService bookingService = BookingService.getInstance();
    private final FareCalculatorService fareCalculatorService = FareCalculatorService.getInstance();

    @Override
    public String getType() {
        return CommandEnum.BOOK_TAXI.getCommand();
    }

    @Override
    public void execute() {
        // get Pickup Point
        LocationEnum pickupPoint = getPickupPoint();
        // get Drop Point
        LocationEnum dropPoint = getDropPoint();
        // get Pickup Time
        LocalTime pickupTime = getPickupTime();

        // Filter Taxis
        List<Taxi> selectedTaxis = filterTaxis(pickupPoint, pickupTime);
        if (selectedTaxis == null) return;

        // select the first Taxi
        Taxi selectedTaxi = selectedTaxis.get(0);
        // calculate Drop Time
        LocalTime dropTime = pickupTime.plusHours(Math.abs(dropPoint.getPoint() - pickupPoint.getPoint()));
        // calculate Amount
        BigDecimal amount = fareCalculatorService.calculateFare(pickupPoint, dropPoint);

        // create Booking
        bookingService.createBooking(
                selectedTaxi,
                pickupTime,
                dropTime,
                pickupPoint.name(),
                dropPoint.name(),
                amount
        );
        log.info("Taxi - " + selectedTaxi.getTaxiNumber() + " is allocated.");
    }

    /**
     * Filter Taxi based on Condition
     * available | nearest | lowest earning
     * @param pickupPoint Customer pickup point
     * @param pickupTime Customer drop point
     * @return list of eligible taxis
     */
    private List<Taxi> filterTaxis(LocationEnum pickupPoint, LocalTime pickupTime) {
        List<Taxi> taxisAvailableAtPickup = taxiService.getAvailableTaxis(pickupTime);
        if(validateIsEmpty(taxisAvailableAtPickup)) return null;

        List<Taxi> nearbyTaxis = taxiService.getNearestTaxis(taxisAvailableAtPickup, pickupPoint);
        if(validateIsEmpty(nearbyTaxis)) return null;

        List<Taxi> leastEarningTaxis = taxiService.getLowestEarnedTaxis(nearbyTaxis);
        if(validateIsEmpty(leastEarningTaxis)) return null;
        return leastEarningTaxis;
    }

    /**
     * Input Customer pickup point
     * @return Location
     */
    private static LocationEnum getPickupPoint() {
        while (true){
            log.info("Enter Pickup Point (A-F): ");
            char pickup = sc.next().toUpperCase().charAt(0);
            LocationEnum pickupPoint = LocationEnum.fromName(String.valueOf(pickup));
            if(pickupPoint != null){
                return pickupPoint;
            }
            log.warning("Please Enter an Valid Pickup Point.");
        }
    }

    /**
     * input Customer drop point
     * @return Location
     */
    private static LocationEnum getDropPoint() {
        while (true){
            log.info("Enter Drop Point (A-F): ");
            char drop = sc.next().toUpperCase().charAt(0);
            LocationEnum dropPoint = LocationEnum.fromName(String.valueOf(drop));
            if(dropPoint != null){
                return dropPoint;
            }
            log.warning("Please Enter an Valid Drop Point.");
        }
    }

    /**
     * Input pickup time
     * @return time
     */
    private static LocalTime getPickupTime(){
        while (true){
            log.info("Enter Pickup Time (in hours): ");
            int pickupTimeInHour = sc.nextInt();
            if(pickupTimeInHour > 0 && pickupTimeInHour <= 24){
                // convert to Local Time
                return LocalTime.of(pickupTimeInHour, ZERO, ZERO);
            }
            log.severe("Please Enter an Valid Pickup Time.");
        }
    }


}
