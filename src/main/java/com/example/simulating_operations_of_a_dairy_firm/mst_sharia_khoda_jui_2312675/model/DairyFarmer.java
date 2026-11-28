package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import com.example.simulating_operations_of_a_dairy_firm.User;

public class DairyFarmer extends User {
    private String farmaddress;
    private String phoneNumber;
    private String bankAccountNo;

    public DairyFarmer(){
        super();
    }
    public DairyFarmer(String userId, String name, String password, String farmaddress,String phoneNumber, String bankAccountNo){
        super(userId,name,password, "Dairy Farmer");
        this.farmaddress = farmaddress;
        this.phoneNumber = phoneNumber;
        this.bankAccountNo = bankAccountNo;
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
    protected boolean logout() {
        return true;
    }
    @Override
    protected boolean login(String userId, String role,String password) {
        return this.userId != null && this.userId.equalsIgnoreCase(userId) && this.password.equals(password);
    }
    @Override
    protected boolean changePassword(String oldPassword, String newPassword){
        if (this.password != null && this.password.equals(oldPassword)){
            this.password = newPassword;
            return true;
        }
        return false;
    }
}
