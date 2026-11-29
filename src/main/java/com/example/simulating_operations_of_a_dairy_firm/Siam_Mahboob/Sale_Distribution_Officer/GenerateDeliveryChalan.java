package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Sale_Distribution_Officer;

import java.io.Serial;
import java.io.Serializable;

public class GenerateDeliveryChalan  implements Serializable {

    final private String chalanId;
    final private String orderId;
    final private String itemsList;
    private boolean isPrintable;

    public String getChalanId() {
        return chalanId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getItemsList() {
        return itemsList;
    }

    public boolean isPrintable() {
        return isPrintable;
    }

    public void setPrintable(boolean printable) {
        isPrintable = printable;

    }

    @Override
    public String toString() {
        return "GenerateDeliveryChalan{" +
                "chalanId='" + chalanId + '\'' +
                ", orderId='" + orderId + '\'' +
                ", itemsList='" + itemsList + '\'' +
                ", isPrintable=" + isPrintable +
                '}';
    }
}
