package com.example.simulating_operations_of_a_dairy_firm;
import java.io.Serializable;
import java.util.UUID;

public abstract class User implements Serializable {
    protected String userId;
    protected String name;
    protected String role;
    protected String password;

    public static String loggedInUserId = "F-101";
    public static String loggedInUserRole = "";

    public User (String userId, String name, String role, String password){
        this.userId = password;
        this.name = name;
        this.role = role;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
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
                ", role='" + role + '\'' +
                ", password='" + password + '\'' +
                '}';
    }


    protected abstract boolean logout();
    protected abstract boolean login(String userId, String role,String password);
    protected abstract boolean changePassword(String oldPassword, String newPassword);
}
