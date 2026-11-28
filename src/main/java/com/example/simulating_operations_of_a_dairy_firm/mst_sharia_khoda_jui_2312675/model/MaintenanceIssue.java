package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;

public class MaintenanceIssue implements Serializable{
    private String equipmentName;
    private  String problemDescription;
    private  LocalDate reportedDate;
    private String status;

    public MaintenanceIssue(String equipmentName, String problemDescription, LocalDate reportedDate, String status) {
        this.equipmentName = equipmentName;
        this.problemDescription = problemDescription;
        this.reportedDate = reportedDate;
        this.status = status;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public String getProblemDescription() {
        return problemDescription;
    }

    public void setProblemDescription(String problemDescription) {
        this.problemDescription = problemDescription;
    }

    public LocalDate getReportedDate() {
        return reportedDate;
    }

    public void setReportedDate(LocalDate reportedDate) {
        this.reportedDate = reportedDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "MaintenanceIssue{" +
                "equipmentName='" + equipmentName + '\'' +
                ", problemDescription='" + problemDescription + '\'' +
                ", reportedDate=" + reportedDate +
                ", status='" + status + '\'' +
                '}';
    }
}
