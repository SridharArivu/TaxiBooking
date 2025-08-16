package service.commands;

import config.LoggerConfig;
import entity.Booking;
import entity.Taxi;
import entity.TaxiBooking;
import enumeration.CommandEnum;
import service.BookingService;
import service.TaxiService;
import utils.CommonUtils;

import java.util.List;
import java.util.logging.Logger;

public class DisplayDetails implements Command{

    static final Logger log = LoggerConfig.getLogger(DisplayDetails.class.getName());
    @Override
    public String getType() {
        return CommandEnum.DISPLAY_DETAILS.getCommand();
    }

    private final TaxiService taxiService = TaxiService.getInstance();

    private final BookingService bookingService = BookingService.getInstance();

    @Override
    public void execute() {
        for (Taxi taxi : taxiService.getAll()) {
            List<TaxiBooking> bookingList = bookingService.getBookingsByTaxi(taxi.getTaxiNumber());
            if(bookingList.isEmpty()) continue;

            log.info("/n Taxi - " + taxi.getTaxiNumber() + " Total Earnings: Rs." + taxi.getTotalEarning());
            log.info(String.format("%-10s %-10s %-5s %-5s %-12s %-9s %-6s%n",
                    "BookingID", "CustomerID", "From", "To", "PickupTime", "DropTime", "Amount"));
            for (TaxiBooking booking : bookingList) {
                log.info(String.format("%-10d %-10d %-5s %-5s %-12s %-9s %-6.2f%n",
                        booking.getId(), booking.getCustomerId(), booking.getPickupPoint(), booking.getDropPoint(),
                        booking.getPickupTime(), booking.getDropTime(), booking.getAmount()));
            }
        }
    }
}
