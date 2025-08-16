package entity;

import java.math.BigDecimal;
import java.time.LocalTime;

public class TaxiBooking extends Booking {

    private Long id;
    private Long customerId;
    private Taxi taxi;

    public TaxiBooking() {
    }

    public TaxiBooking(Long id, Long customerId, Taxi taxi, LocalTime pickupTime, LocalTime dropTime, String pickupPoint, String dropPoint, BigDecimal amount) {
        super(pickupTime, dropTime, pickupPoint, dropPoint, amount);
        this.id = id;
        this.customerId = customerId;
        this.taxi = taxi;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Taxi getTaxi() {
        return taxi;
    }

    public void setTaxi(Taxi taxi) {
        this.taxi = taxi;
    }
}
