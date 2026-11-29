package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Sale_Distribution_Officer;

import java.io.Serializable;

public class RegisterNewDealer  implements Serializable {
    final private String dealerId;
    final private String dealerName;
    private String address;
    private String phone;
    final private String tradeLicenceNo;

    public RegisterNewDealer(String dealerId, String dealerName, String tradeLicenceNo, String phone, String address) {
        this.dealerId = dealerId;
        this.dealerName = dealerName;
        this.tradeLicenceNo = tradeLicenceNo;
        this.phone = phone;
        this.address = address;
    }

    public String getDealerId() {
        return dealerId;
    }

    public String getDealerName() {
        return dealerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getTradeLicenceNo() {
        return tradeLicenceNo;
    }

    @Override
    public String toString() {
        return "RegisterNewDealer{" +
                "dealerId='" + dealerId + '\'' +
                ", dealerName='" + dealerName + '\'' +
                ", address='" + address + '\'' +
                ", phone='" + phone + '\'' +
                ", tradeLicenceNo='" + tradeLicenceNo + '\'' +
                '}';
    }
}
