package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Sale_Distribution_Officer;

import java.io.Serializable;

public class ViewSalesSummary  implements Serializable {

    final private String summaryId;
    final private String searchFilter;
    final private float totalSales;

    public ViewSalesSummary(String summaryId, String searchFilter, float totalSales) {
        this.summaryId = summaryId;
        this.searchFilter = searchFilter;
        this.totalSales = totalSales;
    }

    public String getSummaryId() {
        return summaryId;
    }

    public String getSearchFilter() {
        return searchFilter;
    }

    public float getTotalSales() {
        return totalSales;
    }

    @Override
    public String toString() {
        return "ViewSalesSummary{" +
                "summaryId='" + summaryId + '\'' +
                ", searchFilter='" + searchFilter + '\'' +
                ", totalSales=" + totalSales +
                '}';
    }
}
