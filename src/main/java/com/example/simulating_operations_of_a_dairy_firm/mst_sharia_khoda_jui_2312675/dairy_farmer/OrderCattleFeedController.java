package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;
import com.example.simulating_operations_of_a_dairy_firm.User;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.OrderCattleFeed;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;


public class OrderCattleFeedController {
    @javafx.fxml.FXML
    private TableView<OrderCattleFeed> cattleFeedOrderTV;
    @javafx.fxml.FXML
    private TableColumn<OrderCattleFeed, Double> feedCostTC;
    @javafx.fxml.FXML
    private TableColumn<OrderCattleFeed, Double> feedQuantityTC;
    @javafx.fxml.FXML
    private TableColumn<OrderCattleFeed, String> orderStatusTC;
    @javafx.fxml.FXML
    private TextField quantityKgTF;
    @javafx.fxml.FXML
    private TableColumn<OrderCattleFeed, String> cattleFeedTypeTC;
    @javafx.fxml.FXML
    private ComboBox<String> selectFeedTypeCB;
    @javafx.fxml.FXML
    private Label orderStatusLabel;

    ArrayList<OrderCattleFeed> feedOrders;

    @javafx.fxml.FXML
    public void initialize(){
        feedOrders = FileManager.readAllObjects("FeedOrder.bin");

        selectFeedTypeCB.getItems().addAll("Green Grass / Fodder","Dairy Concentrate Mix","Dry Hay/ Straw","Mineral & Vitamin Supplemont","Silage");

        cattleFeedTypeTC.setCellValueFactory(new PropertyValueFactory<>("cattleFeedType"));
        feedQuantityTC.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        feedCostTC.setCellValueFactory(new PropertyValueFactory<>("cost"));
        orderStatusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        for (OrderCattleFeed order : feedOrders){
            if (order.getFarmerId().equals(User.loggedInUserId)) {
                cattleFeedOrderTV.getItems().add(order);
            }
        }
    }

    @javafx.fxml.FXML
    public void submitFeedOrderOA(ActionEvent actionEvent) {
        String feedType = selectFeedTypeCB.getValue();
        String qtyText = quantityKgTF.getText().trim();

        if (feedType == null || qtyText.isEmpty()){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please select feed type and enter quantity." );
            return;
        }
        try {
            double qty = Double.parseDouble(qtyText);
            if (qty <= 0){
                showAlert("Validation Error", Alert.AlertType.WARNING, "Quantity must be greater than zero." );
                return;
            }
            double unitPrice = feedType.contains("80")? 80.0 : (feedType.contains("50")? 50.0 : 40.0);
            double totalCost = qty * unitPrice;
            OrderCattleFeed order = new OrderCattleFeed(User.loggedInUserId,feedType,qty,totalCost,"Pending Deduction");
            feedOrders.add(order);
            FileManager.appendObject("FeedOrder.bin",order);

            orderStatusLabel.setText("Order Placed");
            cattleFeedOrderTV.getItems().add(order);
            showAlert("Success", Alert.AlertType.INFORMATION, "Cattle feed order submitted successfully." );
            clear();
        } catch (NumberFormatException e) {
            showAlert("Input Error", Alert.AlertType.WARNING, "Quantity must be a numeric value." );
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "An error occurred while saving the order.");
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardOnAction(ActionEvent actionEvent) throws IOException {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_dairy_firm/mst_sharia_khoda_jui_2312675_fxml-views/DairyFarmerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Dairy Farmer Dashboard");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e){
            showAlert("Navigation Error",Alert.AlertType.ERROR,"Unable to load the dashboard.");
        }

    }
    private void showAlert(String title, Alert.AlertType alertType, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    public void clear(){
        quantityKgTF.clear();
        selectFeedTypeCB.setValue(null);
    }
}
