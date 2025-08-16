package entity;

import java.math.BigDecimal;

public class Taxi {
    private Long id;
    private String currentPoint;
    private String taxiNumber;
    private BigDecimal totalEarning;

    public Taxi() {
    }

    public Taxi(Long id, String currentPoint, String taxiNumber, BigDecimal totalEarning) {
        this.id = id;
        this.currentPoint = currentPoint;
        this.taxiNumber = taxiNumber;
        this.totalEarning = totalEarning;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCurrentPoint() {
        return currentPoint;
    }

    public void setCurrentPoint(String currentPoint) {
        this.currentPoint = currentPoint;
    }

    public String getTaxiNumber() {
        return taxiNumber;
    }

    public void setTaxiNumber(String taxiNumber) {
        this.taxiNumber = taxiNumber;
    }

    public BigDecimal getTotalEarning() {
        return totalEarning;
    }

    public void setTotalEarning(BigDecimal totalEarning) {
        this.totalEarning = totalEarning;
    }
}
