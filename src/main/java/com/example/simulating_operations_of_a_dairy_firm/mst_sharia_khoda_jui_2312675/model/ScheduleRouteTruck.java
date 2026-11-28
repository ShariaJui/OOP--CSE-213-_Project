package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;

public class ScheduleRouteTruck implements Serializable {
    private String truckId;
    private String driverId;
    private String routeLocation;
    private LocalDate scheduleDate;

    public ScheduleRouteTruck(String truckId, String driverId, String routeLocation, LocalDate scheduleDate) {
        this.truckId = truckId;
        this.driverId = driverId;
        this.routeLocation = routeLocation;
        this.scheduleDate = scheduleDate;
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

    public String getRouteLocation() {
        return routeLocation;
    }

    public void setRouteLocation(String routeLocation) {
        this.routeLocation = routeLocation;
    }

    public LocalDate getScheduleDate() {
        return scheduleDate;
    }

    public void setScheduleDate(LocalDate scheduleDate) {
        this.scheduleDate = scheduleDate;
    }

    @Override
    public String toString() {
        return "ScheduleRouteTruck{" +
                "truckId='" + truckId + '\'' +
                ", driverId='" + driverId + '\'' +
                ", routeLocation='" + routeLocation + '\'' +
                ", scheduleDate=" + scheduleDate +
                '}';
    }
}
