package utils;

import config.LoggerConfig;
import entity.Taxi;
import enumeration.ErrorCodeEnum;
import service.commands.BookTaxi;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Logger;

import static enumeration.ErrorCodeEnum.NO_TAXI_AVAILABLE;
import static utils.Constants.TAXI_BASE_ID;

public class CommonUtils {

    static final Logger log = LoggerConfig.getLogger(BookTaxi.class.getName());
    public static String getErrorMessage(ErrorCodeEnum errorCodeEnum, String... params){
        String formattedMessage = String.format(errorCodeEnum.getMessage(), (Object[]) params);
        return String.join(Constants.EMPTY_SPACE,
                errorCodeEnum.getCode(),
                formattedMessage);
    }

    public static String getTaxiNumber(Long taxiNo){
        return String.join(Constants.EMPTY_SPACE, TAXI_BASE_ID, String.format("%04d", taxiNo));
    }

    public static Boolean validateIsEmpty(List<Taxi> taxis){
        if(taxis.isEmpty()){
            log.severe(getErrorMessage(NO_TAXI_AVAILABLE));
            return true;
        }
        return false;
    }

    public static String localTimeToString(LocalTime time){
        return time.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }
}
