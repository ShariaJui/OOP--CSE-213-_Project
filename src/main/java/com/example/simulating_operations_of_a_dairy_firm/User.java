package com.example.simulating_operations_of_a_dairy_firm;
import java.io.Serializable;
import java.util.UUID;

public abstract class User implements Serializable {
    protected String userId;
    protected String name;
    protected String bankAccount;
    protected String password;

    public static String loggedInUserId = "F-101";
    public static String loggedInUserRole = "";

    public User (String userId, String name, String bankAccount, String password){
        this.userId = password;
        this.name = name;
        this.bankAccount = bankAccount;
        this.password = password;
    }

    public User(){
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", bankAccount='" + bankAccount + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
    public void signUpExternal (String name,String bankAccount, String password){
        this.userId = UUID.randomUUID().toString();
        this.name = name;
        this.bankAccount = bankAccount;
        this.password = password;
    }

    protected abstract boolean logout();
    protected abstract boolean login(String UserType, String bankAccount,String password);
    protected abstract boolean changePassword(String oldPassword, String newPassword);
}
