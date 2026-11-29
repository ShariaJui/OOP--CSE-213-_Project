package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;

public class QualityTest implements Serializable {
    private String farmerOrBatchId;
    private double phLevel;
    private String purityStatus;
    private LocalDate testDate;

    public QualityTest(String farmerOrBatchId, double phLevel, String purityStatus, LocalDate testDate) {
        this.farmerOrBatchId = farmerOrBatchId;
        this.phLevel = phLevel;
        this.purityStatus = purityStatus;
        this.testDate = testDate;
    }

    public String getFarmerOrBatchId() {
        return farmerOrBatchId;
    }

    public void setFarmerOrBatchId(String farmerOrBatchId) {
        this.farmerOrBatchId = farmerOrBatchId;
    }

    public double getPhLevel() {
        return phLevel;
    }

    public void setPhLevel(double phLevel) {
        this.phLevel = phLevel;
    }

    public String getPurityStatus() {
        return purityStatus;
    }

    public void setPurityStatus(String purityStatus) {
        this.purityStatus = purityStatus;
    }

    public LocalDate getTestDate() {
        return testDate;
    }

    public void setTestDate(LocalDate testDate) {
        this.testDate = testDate;
    }

    @Override
    public String toString() {
        return "QualityTest{" +
                "farmerOrBatchId='" + farmerOrBatchId + '\'' +
                ", phLevel=" + phLevel +
                ", purityStatus='" + purityStatus + '\'' +
                ", testDate=" + testDate +
                '}';
    }
}
