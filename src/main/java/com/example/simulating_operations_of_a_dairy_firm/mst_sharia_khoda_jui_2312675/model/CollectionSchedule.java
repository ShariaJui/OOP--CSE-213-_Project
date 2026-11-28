package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;

public class CollectionSchedule implements Serializable {
    private String truckId;
    private String driverId;
    private String routeZone;
    private LocalDate visitDate;
    private String visitTime;

    public CollectionSchedule(String truckId, String driverId, String routeZone, LocalDate visitDate, String visitTime) {
        this.truckId = truckId;
        this.driverId = driverId;
        this.routeZone = routeZone;
        this.visitDate = visitDate;
        this.visitTime = visitTime;
    }

    public String getTruckId() {
        return truckId;
    }

    public void setTruckId(String truckId) {
        this.truckId = truckId;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public String getRouteZone() {
        return routeZone;
    }

    public void setRouteZone(String routeZone) {
        this.routeZone = routeZone;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(LocalDate visitDate) {
        this.visitDate = visitDate;
    }

    public String getVisitTime() {
        return visitTime;
    }

    public void setVisitTime(String visitTime) {
        this.visitTime = visitTime;
    }

    @Override
    public String toString() {
        return "CollectionSchedule{" +
                "truckId='" + truckId + '\'' +
                ", driverId='" + driverId + '\'' +
                ", routeZone='" + routeZone + '\'' +
                ", visitDate=" + visitDate +
                ", visitTime='" + visitTime + '\'' +
                '}';
    }
}
