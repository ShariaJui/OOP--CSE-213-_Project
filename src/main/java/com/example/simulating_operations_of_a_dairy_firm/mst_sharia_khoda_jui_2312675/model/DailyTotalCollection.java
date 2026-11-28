package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;

public class DailyTotalCollection implements Serializable {
    private LocalDate date;
    private double totalLiters;
    private double averageFat;
    private double averagePh;

    public DailyTotalCollection(LocalDate date, double totalLiters, double averageFat, double averagePh) {
        this.date = date;
        this.totalLiters = totalLiters;
        this.averageFat = averageFat;
        this.averagePh = averagePh;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getTotalLiters() {
        return totalLiters;
    }

    public void setTotalLiters(double totalLiters) {
        this.totalLiters = totalLiters;
    }

    public double getAverageFat() {
        return averageFat;
    }

    public void setAverageFat(double averageFat) {
        this.averageFat = averageFat;
    }

    public double getAveragePh() {
        return averagePh;
    }

    public void setAveragePh(double averagePh) {
        this.averagePh = averagePh;
    }

    @Override
    public String toString() {
        return "DailyTotalCollection{" +
                "date=" + date +
                ", totalLiters=" + totalLiters +
                ", averageFat=" + averageFat +
                ", averagePh=" + averagePh +
                '}';
    }
}
