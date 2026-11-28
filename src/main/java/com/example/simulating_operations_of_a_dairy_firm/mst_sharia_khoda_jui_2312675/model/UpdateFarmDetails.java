package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;

public class UpdateFarmDetails implements Serializable {
    private String farmerId;
    private String farmaddress;
    private String phoneNumber;
    private String bankAccountNo;

    public UpdateFarmDetails(String farmerId, String farmaddress, String phoneNumber, String bankAccountNo) {
        this.farmerId = farmerId;
        this.farmaddress = farmaddress;
        this.phoneNumber = phoneNumber;
        this.bankAccountNo = bankAccountNo;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public String getFarmaddress() {
        return farmaddress;
    }

    public void setFarmaddress(String farmaddress) {
        this.farmaddress = farmaddress;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBankAccountNo() {
        return bankAccountNo;
    }

    public void setBankAccountNo(String bankAccountNo) {
        this.bankAccountNo = bankAccountNo;
    }

    @Override
    public String toString() {
        return "UpdateFarmDetails{" +
                "farmerId='" + farmerId + '\'' +
                ", farmaddress='" + farmaddress + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", bankAccountNo='" + bankAccountNo + '\'' +
                '}';
    }
}
