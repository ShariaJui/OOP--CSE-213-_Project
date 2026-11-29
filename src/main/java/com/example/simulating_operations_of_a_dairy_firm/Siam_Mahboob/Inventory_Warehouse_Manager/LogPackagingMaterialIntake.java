package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Inventory_Warehouse_Manager;

import java.io.Serializable;

public class LogPackagingMaterialIntake  implements Serializable {
    public LogPackagingMaterialIntake(String intakeId, int filmQty, int cartonQty, int bottleQty, int rawMaterialStockLevel) {
        this.intakeId = intakeId;
        this.filmQty = filmQty;
        this.cartonQty = cartonQty;
        this.bottleQty = bottleQty;
        this.rawMaterialStockLevel = rawMaterialStockLevel;
    }

    final private String intakeId;
    final private int filmQty;
    final private int cartonQty;
    final private int bottleQty;
    final private int rawMaterialStockLevel;

    public String getIntakeId() {
        return intakeId;
    }

    public int getFilmQty() {
        return filmQty;
    }

    public int getCartonQty() {
        return cartonQty;
    }

    public int getBottleQty() {
        return bottleQty;
    }

    public int getRawMaterialStockLevel() {
        return rawMaterialStockLevel;
    }

    @Override
    public String toString() {
        return "LogPackagingMaterialIntake{" +
                "intakeId='" + intakeId + '\'' +
                ", filmQty=" + filmQty +
                ", cartonQty=" + cartonQty +
                ", bottleQty=" + bottleQty +
                ", rawMaterialStockLevel=" + rawMaterialStockLevel +
                '}';
    }
}
