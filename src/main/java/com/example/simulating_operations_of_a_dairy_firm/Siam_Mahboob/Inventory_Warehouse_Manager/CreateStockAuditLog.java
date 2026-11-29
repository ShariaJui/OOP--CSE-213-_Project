package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Inventory_Warehouse_Manager;

import java.io.Serializable;

public class CreateStockAuditLog  implements Serializable {

    final private String auditId;
    final private int systemCount;
    final private int physicalCount;
    final private int variance;

    public CreateStockAuditLog(String auditId, int systemCount, int physicalCount, int variance) {
        this.auditId = auditId;
        this.systemCount = systemCount;
        this.physicalCount = physicalCount;
        this.variance = variance;
    }

    public String getAuditId() {
        return auditId;
    }

    public int getSystemCount() {
        return systemCount;
    }

    public int getPhysicalCount() {
        return physicalCount;
    }

    public int getVariance() {
        return variance;
    }

    @Override
    public String toString() {
        return "CreateStockAuditLog{" +
                "auditId='" + auditId + '\'' +
                ", systemCount=" + systemCount +
                ", physicalCount=" + physicalCount +
                ", variance=" + variance +
                '}';
    }
}
