package enumeration;

public enum ErrorCodeEnum {

    INVALID_LOCATION("ERR001","Invalid Location: %s"),
    INVALID_COMMAND("ERR002", "Invalid Command: %s"),
    NO_TAXI_AVAILABLE("ERR003",  "Booking rejected. No taxis available.");

    private final String code;
    private final String message;

    ErrorCodeEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode(){return this.code;}
    public String getMessage(){return this.message;}
}
