package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;

public class RecordRejectedBatch implements Serializable {
    private String farmerId;
    private double rejectedVolume;
    private String rejectionReason;
    private LocalDate date;

    public RecordRejectedBatch(String farmerId, double rejectedVolume, String rejectionReason, LocalDate date) {
        this.farmerId = farmerId;
        this.rejectedVolume = rejectedVolume;
        this.rejectionReason = rejectionReason;
        this.date = date;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public double getRejectedVolume() {
        return rejectedVolume;
    }

    public void setRejectedVolume(double rejectedVolume) {
        this.rejectedVolume = rejectedVolume;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "RecordRejectedBatch{" +
                "farmerId='" + farmerId + '\'' +
                ", rejectedVolume=" + rejectedVolume +
                ", rejectionReason='" + rejectionReason + '\'' +
                ", date=" + date +
                '}';
    }
}
