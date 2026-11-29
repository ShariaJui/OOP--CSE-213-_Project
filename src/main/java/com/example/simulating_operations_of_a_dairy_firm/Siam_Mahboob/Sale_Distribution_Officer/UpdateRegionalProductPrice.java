package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Sale_Distribution_Officer;

import java.io.Serializable;

public class UpdateRegionalProductPrice  implements Serializable {
    final private String priceId;
    final private String product;
    final private String region;
    private float unitSellingPrice;

    public UpdateRegionalProductPrice(String priceId, String product, String region, float unitSellingPrice) {
        this.priceId = priceId;
        this.product = product;
        this.region = region;
        this.unitSellingPrice = unitSellingPrice;
    }

    public String getPriceId() {
        return priceId;
    }

    public String getProduct() {
        return product;
    }

    public String getRegion() {
        return region;
    }

    public float getUnitSellingPrice() {
        return unitSellingPrice;
    }

    public void setUnitSellingPrice(float unitSellingPrice) {
        this.unitSellingPrice = unitSellingPrice;
    }

    @Override
    public String toString() {
        return "UpdateRegionalProductPrice{" +
                "priceId='" + priceId + '\'' +
                ", product='" + product + '\'' +
                ", region='" + region + '\'' +
                ", unitSellingPrice=" + unitSellingPrice +
                '}';
    }
}
