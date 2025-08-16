package utils;

import java.math.BigDecimal;

public final class Constants {

    public static final String EMPTY_SPACE = " ";
    public static final String TAXI_BASE_ID = "TN25";
    public static final int ZERO = 0;
    public static final BigDecimal BASE_AMOUNT = BigDecimal.valueOf(100);
    public static final Long BASE_KM = 5L;
    public static final BigDecimal RECURRING_AMOUNT_PER_KM = BigDecimal.valueOf(10);
    public static final Long DISTANCE_BETWEEN_TWO_POINTS = 15L;

    private Constants() {
    }
}
