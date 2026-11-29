package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Inventory_Warehouse_Manager;

import java.io.Serializable;

public class UpdateStockMinimumThreshhold  implements Serializable {


    final private String thresholdId;
    final private String productCode;
    private int minStockThreshold;
    private boolean isLowStockWarningActive;


    public UpdateStockMinimumThreshhold(String thresholdId, String productCode, int minStockThreshold, boolean isLowStockWarningActive) {
        this.thresholdId = thresholdId;
        this.productCode = productCode;
        this.minStockThreshold = minStockThreshold;
        this.isLowStockWarningActive = isLowStockWarningActive;
    }

    public String getThresholdId() {
        return thresholdId;
    }

    public String getProductCode() {
        return productCode;
    }

    public int getMinStockThreshold() {
        return minStockThreshold;
    }

    public void setMinStockThreshold(int minStockThreshold) {
        this.minStockThreshold = minStockThreshold;
    }

    public boolean isLowStockWarningActive() {
        return isLowStockWarningActive;
    }

    public void setLowStockWarningActive(boolean lowStockWarningActive) {
        isLowStockWarningActive = lowStockWarningActive;
    }

    @Override
    public String toString() {
        return "UpdateStockMinimumThreshhold{" +
                "thresholdId='" + thresholdId + '\'' +
                ", productCode='" + productCode + '\'' +
                ", minStockThreshold=" + minStockThreshold +
                ", isLowStockWarningActive=" + isLowStockWarningActive +
                '}';
    }
}
