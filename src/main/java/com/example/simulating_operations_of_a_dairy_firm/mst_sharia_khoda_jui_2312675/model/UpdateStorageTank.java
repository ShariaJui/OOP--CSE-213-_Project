package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;

public class UpdateStorageTank implements Serializable {
    private String tankId;
    private double currentVolume;
    private double currentTemperature;

    public UpdateStorageTank(String tankId, double currentVolume, double currentTemperature) {
        this.tankId = tankId;
        this.currentVolume = currentVolume;
        this.currentTemperature = currentTemperature;
    }

    public String getTankId() {
        return tankId;
    }

    public void setTankId(String tankId) {
        this.tankId = tankId;
    }

    public double getCurrentVolume() {
        return currentVolume;
    }

    public void setCurrentVolume(double currentVolume) {
        this.currentVolume = currentVolume;
    }

    public double getCurrentTemperature() {
        return currentTemperature;
    }

    public void setCurrentTemperature(double currentTemperature) {
        this.currentTemperature = currentTemperature;
    }

    @Override
    public String toString() {
        return "UpdateStorageTank{" +
                "tankId='" + tankId + '\'' +
                ", currentVolume=" + currentVolume +
                ", currentTemperature=" + currentTemperature +
                '}';
    }
}
