package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Inventory_Warehouse_Manager;

import java.io.Serializable;

public class RecordDamagedStock  implements Serializable {

    final private String damageId;
    final private String productCode;
    final private int damagedCount;
    final private String causeOfDamage;

    public RecordDamagedStock(String damageId, String productCode, int damagedCount, String causeOfDamage) {
        this.damageId = damageId;
        this.productCode = productCode;
        this.damagedCount = damagedCount;
        this.causeOfDamage = causeOfDamage;
    }

    public String getDamageId() {
        return damageId;
    }

    public String getProductCode() {
        return productCode;
    }

    public int getDamagedCount() {
        return damagedCount;
    }

    public String getCauseOfDamage() {
        return causeOfDamage;
    }

    @Override
    public String toString() {
        return "RecordDamagedStock{" +
                "damageId='" + damageId + '\'' +
                ", productCode='" + productCode + '\'' +
                ", damagedCount=" + damagedCount +
                ", causeOfDamage='" + causeOfDamage + '\'' +
                '}';
    }
}
