package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;

public class OrderCattleFeed implements Serializable {
    private String farmerId;
    private String cattleFeedType;
    private double quantity;
    private double cost;
    private String status;

    public OrderCattleFeed(String farmerId, String cattleFeedType, double quantity, double cost, String status) {
        this.farmerId = farmerId;
        this.cattleFeedType = cattleFeedType;
        this.quantity = quantity;
        this.cost = cost;
        this.status = status;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public String getCattleFeedType() {
        return cattleFeedType;
    }

    public void setCattleFeedType(String cattleFeedType) {
        this.cattleFeedType = cattleFeedType;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "OrderCattleFeed{" +
                "farmerId='" + farmerId + '\'' +
                ", cattleFeedType='" + cattleFeedType + '\'' +
                ", quantity=" + quantity +
                ", cost=" + cost +
                ", status='" + status + '\'' +
                '}';
    }
}
