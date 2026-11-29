package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Sale_Distribution_Officer;

import java.io.Serializable;

public class CreateSalesOrder  implements Serializable {

    final private String orderId;
    final private String dealerId;
    final private String product;
    private int quantity;
    private String deliveryDate;
    private String creditStatus;

    public CreateSalesOrder(String orderId, String dealerId, String product, int quantity, String deliveryDate, String creditStatus) {
        this.orderId = orderId;
        this.dealerId = dealerId;
        this.product = product;
        this.quantity = quantity;
        this.deliveryDate = deliveryDate;
        this.creditStatus = creditStatus;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getDealerId() {
        return dealerId;
    }

    public String getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getCreditStatus() {
        return creditStatus;
    }

    public void setCreditStatus(String creditStatus) {
        this.creditStatus = creditStatus;
    }

    @Override
    public String toString() {
        return "CreateSalesOrder{" +
                "orderId='" + orderId + '\'' +
                ", dealerId='" + dealerId + '\'' +
                ", product='" + product + '\'' +
                ", quantity=" + quantity +
                ", deliveryDate='" + deliveryDate + '\'' +
                ", creditStatus='" + creditStatus + '\'' +
                '}';
    }
}
