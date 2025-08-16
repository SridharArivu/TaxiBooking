package config;

import enumeration.ErrorCodeEnum;
import enumeration.LocationEnum;
import utils.CommonUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class MapConfig {

    private static final Logger log = LoggerConfig.getLogger(MapConfig.class.getName());

    private static final Map<String, Integer> distanceMap = new HashMap<>();

    static {
        List<String> points = LocationEnum.getAllLocations();
        for (String point: points) {
            distanceMap.put(point, 5);
        }
    }

    public static void addDistance(String point, Integer distance){
        distanceMap.put(point,distance);
    }

    public static Integer getDistance(String pickupPoint, String dropPoint){
        Integer start = distanceMap.get(pickupPoint);
        if(start == null){
            log.severe(CommonUtils.getErrorMessage(ErrorCodeEnum.INVALID_LOCATION, pickupPoint));
            return null;
        }
        Integer end = distanceMap.get(dropPoint);
        if(end == null){
            log.severe(CommonUtils.getErrorMessage(ErrorCodeEnum.INVALID_LOCATION, dropPoint));
            return null;
        }
        return Math.abs(end - start);
    }
}
