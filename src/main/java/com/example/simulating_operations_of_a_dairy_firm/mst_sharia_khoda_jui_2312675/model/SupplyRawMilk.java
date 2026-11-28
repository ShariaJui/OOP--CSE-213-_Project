package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;

public class SupplyRawMilk implements Serializable {
    private String farmerId;
    private double milkQuality;
    private double fatPercentage;
    private LocalDate supplyDate;

    public SupplyRawMilk(String farmerId, double milkQuality, double fatPercentage, LocalDate supplyDate){
        this.farmerId = farmerId;
        this.milkQuality = milkQuality;
        this.fatPercentage = fatPercentage;
        this.supplyDate = supplyDate;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public double getMilkQuality() {
        return milkQuality;
    }

    public void setMilkQuality(double milkQuality) {
        this.milkQuality = milkQuality;
    }

    public double getFatPercentage() {
        return fatPercentage;
    }

    public void setFatPercentage(double fatPercentage) {
        this.fatPercentage = fatPercentage;
    }

    public LocalDate getSupplyDate() {
        return supplyDate;
    }

    public void setSupplyDate(LocalDate supplyDate) {
        this.supplyDate = supplyDate;
    }

    @Override
    public String toString() {
        return "SupplyRawMilk{" +
                "farmerId='" + farmerId + '\'' +
                ", milkQuality=" + milkQuality +
                ", fatPercentage=" + fatPercentage +
                ", supplyDate=" + supplyDate +
                '}';
    }
}
