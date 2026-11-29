package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Sale_Distribution_Officer;

import java.io.Serializable;

public class SubmitSalesForecast  implements Serializable {

    final private String forecastId;
    final private String targetMonth;
    final private String productLine;
    private int salesQuantity;

    public SubmitSalesForecast(String forecastId, String targetMonth, String productLine, int salesQuantity) {
        this.forecastId = forecastId;
        this.targetMonth = targetMonth;
        this.productLine = productLine;
        this.salesQuantity = salesQuantity;
    }

    public String getForecastId() {
        return forecastId;
    }

    public String getTargetMonth() {
        return targetMonth;
    }

    public String getProductLine() {
        return productLine;
    }

    public int getSalesQuantity() {
        return salesQuantity;
    }

    public void setSalesQuantity(int salesQuantity) {
        this.salesQuantity = salesQuantity;
    }

    @Override
    public String toString() {
        return "SubmitSalesForecast{" +
                "forecastId='" + forecastId + '\'' +
                ", targetMonth='" + targetMonth + '\'' +
                ", productLine='" + productLine + '\'' +
                ", salesQuantity=" + salesQuantity +
                '}';
    }
}
