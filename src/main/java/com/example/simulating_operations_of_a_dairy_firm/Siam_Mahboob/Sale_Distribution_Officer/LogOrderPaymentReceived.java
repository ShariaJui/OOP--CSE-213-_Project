package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Sale_Distribution_Officer;

import java.io.Serializable;

public class LogOrderPaymentReceived  implements Serializable {
    final private String paymentId;
    final private String dealerId;
    final private String orderId;
    final private String paymentMethod;
    final private float amount;
    final private String transactionRefNo;
    private float invoiceBalance;

    public LogOrderPaymentReceived(String paymentId, String dealerId, String orderId, String paymentMethod, float amount, String transactionRefNo, float invoiceBalance) {
        this.paymentId = paymentId;
        this.dealerId = dealerId;
        this.orderId = orderId;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.transactionRefNo = transactionRefNo;
        this.invoiceBalance = invoiceBalance;

    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getDealerId() {
        return dealerId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public float getAmount() {
        return amount;
    }

    public String getTransactionRefNo() {
        return transactionRefNo;
    }

    public float getInvoiceBalance() {
        return invoiceBalance;
    }

    public void setInvoiceBalance(float invoiceBalance) {
        this.invoiceBalance = invoiceBalance;
    }

    @Override
    public String toString() {
        return "LogOrderPaymentReceived{" +
                "paymentId='" + paymentId + '\'' +
                ", dealerId='" + dealerId + '\'' +
                ", orderId='" + orderId + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", amount=" + amount +
                ", transactionRefNo='" + transactionRefNo + '\'' +
                ", invoiceBalance=" + invoiceBalance +
                '}';
    }
}
