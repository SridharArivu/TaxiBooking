import config.LoggerConfig;
import config.MapConfig;
import enumeration.CommandEnum;
import service.BookingService;
import service.TaxiService;
import service.commands.CommandDispatcher;

import java.util.Scanner;
import java.util.logging.Logger;


public class TaxiBookingSystem {
    static final TaxiService taxiService = TaxiService.getInstance();
    static final Logger log = LoggerConfig.getLogger(TaxiBookingSystem.class.getName());

    static final CommandDispatcher dispatcher = new CommandDispatcher();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        log.info("Enter number of taxis: ");
        int numTaxis = sc.nextInt();
        sc.nextLine(); // fix: consume newline
        taxiService.initializeTaxis(numTaxis);

        while (true) {
            log.info("\n1. Book Taxi\n2. Display Taxi Details\n3. Exit");
            log.info("Enter your choice: ");
            String choice = sc.nextLine();
            dispatcher.dispatch(choice);
        }
    }

}