package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Inventory_Warehouse_Manager;

import java.io.Serializable;

public class RecordColdStorageTemperature  implements Serializable {
    public RecordColdStorageTemperature(String logId, String storageUnitId, String timeSlot, float temperatureCelsius) {
        this.logId = logId;
        this.storageUnitId = storageUnitId;
        this.timeSlot = timeSlot;
        this.temperatureCelsius = temperatureCelsius;
    }

    final private String logId;
    final private String storageUnitId;
    final private String timeSlot;
    final private float temperatureCelsius;

    public String getLogId() {
        return logId;
    }

    public String getStorageUnitId() {
        return storageUnitId;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public float getTemperatureCelsius() {
        return temperatureCelsius;
    }

    @Override
    public String toString() {
        return "RecordColdStorageTemperature{" +
                "logId='" + logId + '\'' +
                ", storageUnitId='" + storageUnitId + '\'' +
                ", timeSlot='" + timeSlot + '\'' +
                ", temperatureCelsius=" + temperatureCelsius +
                '}';
    }
}
