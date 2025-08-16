package entity;

import java.math.BigDecimal;
import java.time.LocalTime;

public abstract class Booking {
    private LocalTime pickupTime;
    private LocalTime dropTime;
    private String pickupPoint;
    private String dropPoint;
    private BigDecimal amount;

    public Booking() {
    }

    public Booking(LocalTime pickupTime, LocalTime dropTime, String pickupPoint, String dropPoint, BigDecimal amount) {
        this.pickupTime = pickupTime;
        this.dropTime = dropTime;
        this.pickupPoint = pickupPoint;
        this.dropPoint = dropPoint;
        this.amount = amount;
    }

    public LocalTime getPickupTime() {
        return pickupTime;
    }

    public void setPickupTime(LocalTime pickupTime) {
        this.pickupTime = pickupTime;
    }

    public LocalTime getDropTime() {
        return dropTime;
    }

    public void setDropTime(LocalTime dropTime) {
        this.dropTime = dropTime;
    }

    public String getPickupPoint() {
        return pickupPoint;
    }

    public void setPickupPoint(String pickupPoint) {
        this.pickupPoint = pickupPoint;
    }

    public String getDropPoint() {
        return dropPoint;
    }

    public void setDropPoint(String dropPoint) {
        this.dropPoint = dropPoint;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
