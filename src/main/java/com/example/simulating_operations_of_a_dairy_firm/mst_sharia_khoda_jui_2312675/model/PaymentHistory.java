package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;

public class PaymentHistory implements Serializable {
    private String farmerId;
    private LocalDate date;
    private double liters;
    private double rate;
    private double totalAmount;

    public PaymentHistory(String farmerId, LocalDate date, double liters, double rate, double totalAmount) {
        this.farmerId = farmerId;
        this.date = date;
        this.liters = liters;
        this.rate = rate;
        this.totalAmount = totalAmount;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getLiters() {
        return liters;
    }

    public void setLiters(double liters) {
        this.liters = liters;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "PaymentHistory{" +
                "farmerId='" + farmerId + '\'' +
                ", date=" + date +
                ", liters=" + liters +
                ", rate=" + rate +
                ", totalAmount=" + totalAmount +
                '}';
    }
}
