package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Inventory_Warehouse_Manager;

import java.io.Serializable;

public class RecordEntryOfFinishedGoods  implements Serializable {

    final private String batchId;
    final private String productType;
    final private int unitCount;
    private String shelfLocation;
    private int stockLevel;

    public RecordEntryOfFinishedGoods(String batchId, String productType, int unitCount, String shelfLocation, int stockLevel) {
        this.batchId = batchId;
        this.productType = productType;
        this.unitCount = unitCount;
        this.shelfLocation = shelfLocation;
        this.stockLevel = stockLevel;
    }

    public String getBatchId() {
        return batchId;
    }

    public String getProductType() {
        return productType;
    }

    public int getUnitCount() {
        return unitCount;
    }

    public String getShelfLocation() {
        return shelfLocation;
    }

    public void setShelfLocation(String shelfLocation) {
        this.shelfLocation = shelfLocation;
    }

    public int getStockLevel() {
        return stockLevel;
    }

    public void setStockLevel(int stockLevel) {
        this.stockLevel = stockLevel;
    }

    @Override
    public String toString() {
        return "RecordEntryOfFinishedGoods{" +
                "batchId='" + batchId + '\'' +
                ", productType='" + productType + '\'' +
                ", unitCount=" + unitCount +
                ", shelfLocation='" + shelfLocation + '\'' +
                ", stockLevel=" + stockLevel +
                '}';
    }
}
