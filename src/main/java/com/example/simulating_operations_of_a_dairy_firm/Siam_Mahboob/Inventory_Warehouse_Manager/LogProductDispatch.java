package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Inventory_Warehouse_Manager;

import java.io.Serializable;

public class LogProductDispatch  implements Serializable {
    public LogProductDispatch(String dispatchId, String dealerId, int productQuantity, String vehicleNumber, String dispatchDate) {
        this.dispatchId = dispatchId;
        this.dealerId = dealerId;
        this.productQuantity = productQuantity;
        this.vehicleNumber = vehicleNumber;
        this.dispatchDate = dispatchDate;
    }

    final private String dispatchId;
    final private String dealerId;
    final private int productQuantity;
    final private String vehicleNumber;
    final private String dispatchDate;

    public String getDispatchId() {
        return dispatchId;
    }

    public String getDealerId() {
        return dealerId;
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getDispatchDate() {
        return dispatchDate;
    }

    @Override
    public String toString() {
        return "LogProductDispatch{" +
                "dispatchId='" + dispatchId + '\'' +
                ", dealerId='" + dealerId + '\'' +
                ", productQuantity=" + productQuantity +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", dispatchDate='" + dispatchDate + '\'' +
                '}';
    }
}
