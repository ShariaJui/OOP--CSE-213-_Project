package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;

public class IssueFarmerReceipt implements Serializable {
    private String receiptId;
    private String farmerId;
    private LocalDate date;
    private double liters;
    private double estimatedAmount;


    public IssueFarmerReceipt(String receiptId, String farmerId, LocalDate date, double liters, double estimatedAmount) {
        this.receiptId = receiptId;
        this.farmerId = farmerId;
        this.date = date;
        this.liters = liters;
        this.estimatedAmount = estimatedAmount;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(String receiptId) {
        this.receiptId = receiptId;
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

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    @Override
    public String toString() {
        return "IssueFarmerReceipt{" +
                "receiptId='" + receiptId + '\'' +
                ", farmerId='" + farmerId + '\'' +
                ", date=" + date +
                ", liters=" + liters +
                ", estimatedAmount=" + estimatedAmount +
                '}';
    }
}
