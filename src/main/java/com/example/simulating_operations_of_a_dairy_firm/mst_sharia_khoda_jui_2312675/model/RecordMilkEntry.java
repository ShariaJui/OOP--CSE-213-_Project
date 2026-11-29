package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;

public class RecordMilkEntry implements Serializable {
    private String farmerId;
    private double milkWeight;
    private double temperature;
    private double fatPercentage;
    private LocalDate entryDate;
    private boolean receiptIssued;

    public RecordMilkEntry(String farmerId, double milkWeight, double temperature, double fatPercentage, LocalDate entryDate, boolean receiptIssued) {
        this.farmerId = farmerId;
        this.milkWeight = milkWeight;
        this.temperature = temperature;
        this.fatPercentage = fatPercentage;
        this.entryDate = entryDate;
        this.receiptIssued = receiptIssued;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public double getMilkWeight() {
        return milkWeight;
    }

    public void setMilkWeight(double milkWeight) {
        this.milkWeight = milkWeight;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getFatPercentage() {
        return fatPercentage;
    }

    public void setFatPercentage(double fatPercentage) {
        this.fatPercentage = fatPercentage;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public boolean isReceiptIssued() {
        return receiptIssued;
    }

    public void setReceiptIssued(boolean receiptIssued) {
        this.receiptIssued = receiptIssued;
    }

    @Override
    public String toString() {
        return "RecordMilkEntry{" +
                "farmerId='" + farmerId + '\'' +
                ", milkWeight=" + milkWeight +
                ", temperature=" + temperature +
                ", fatPercentage=" + fatPercentage +
                ", entryDate=" + entryDate +
                ", receiptIssued=" + receiptIssued +
                '}';
    }
}
