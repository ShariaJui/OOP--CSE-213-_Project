package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;

public class ReportHealthConcern implements Serializable {
    private String farmerId;
    private int sickCattleCount;
    private String urgencyLevel;
    private String symptoms;

    public ReportHealthConcern(String farmerId, int sickCattleCount, String urgencyLevel, String symptoms) {
        this.farmerId = farmerId;
        this.sickCattleCount = sickCattleCount;
        this.urgencyLevel = urgencyLevel;
        this.symptoms = symptoms;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public int getSickCattleCount() {
        return sickCattleCount;
    }

    public void setSickCattleCount(int sickCattleCount) {
        this.sickCattleCount = sickCattleCount;
    }

    public String getUrgencyLevel() {
        return urgencyLevel;
    }

    public void setUrgencyLevel(String urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    @Override
    public String toString() {
        return "ReportHealthConcern{" +
                "farmerId='" + farmerId + '\'' +
                ", sickCattleCount=" + sickCattleCount +
                ", urgencyLevel='" + urgencyLevel + '\'' +
                ", symptoms='" + symptoms + '\'' +
                '}';
    }
}
