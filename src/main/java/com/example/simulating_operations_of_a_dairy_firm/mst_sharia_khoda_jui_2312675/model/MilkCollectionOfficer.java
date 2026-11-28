package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import com.example.simulating_operations_of_a_dairy_firm.User;

public class MilkCollectionOfficer extends User {
    public MilkCollectionOfficer() {
        super();
    }
    public MilkCollectionOfficer(String userId, String name, String password){
        super(userId, name, password, "Milk Collection Officer");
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
