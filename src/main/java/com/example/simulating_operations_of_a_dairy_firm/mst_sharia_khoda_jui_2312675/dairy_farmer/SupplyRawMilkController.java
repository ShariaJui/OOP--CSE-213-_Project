package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;
import com.example.simulating_operations_of_a_dairy_firm.User;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.SupplyRawMilk;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class SupplyRawMilkController {
    @javafx.fxml.FXML
    private TextField milkQuantityTF;
    @javafx.fxml.FXML
    private TableColumn<SupplyRawMilk, LocalDate> supplyDateTC;
    @javafx.fxml.FXML
    private DatePicker milkSupplyDateDP;
    @javafx.fxml.FXML
    private Label submitMilkStatusLabel;
    @javafx.fxml.FXML
    private Label supplyRawMilkPortalLabel;
    @javafx.fxml.FXML
    private TableColumn<SupplyRawMilk, Double> fatPercentageTC;
    @javafx.fxml.FXML
    private TableView<SupplyRawMilk> supplyRawMilkTV;
    @javafx.fxml.FXML
    private TableColumn<SupplyRawMilk, Double> milkQuantityTC;
    @javafx.fxml.FXML
    private TextField fatPercentageTF;

    ArrayList<SupplyRawMilk> supplyRawMilkList;

    @javafx.fxml.FXML
    public void initialize(){
        supplyRawMilkList = FileManager.readAllObjects("MilkSupply.bin");

        supplyDateTC.setCellValueFactory(new PropertyValueFactory<>("supplyDate"));
        milkQuantityTC.setCellValueFactory(new PropertyValueFactory<>("milkQuantity"));
        fatPercentageTC.setCellValueFactory(new PropertyValueFactory<>("fatPercentage"));

        for (SupplyRawMilk item : supplyRawMilkList){
            if (item.getFarmerId().equals(User.loggedInUserId)) {
                supplyRawMilkTV.getItems().add(item);
            }
        }
    }

    @javafx.fxml.FXML
    public void submitMilkSupplyOA(ActionEvent actionEvent) {
        String qtyText = milkQuantityTF.getText().trim();
        String fatText = fatPercentageTF.getText().trim();
        LocalDate date = milkSupplyDateDP.getValue();

        if (qtyText.isEmpty() || fatText.isEmpty() || date == null){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please fill in all fields." );
            return;
        }
        try {
            double qty = Double.parseDouble(qtyText);
            double fat = Double.parseDouble(fatText);
            if (qty <= 0 || fat <= 0){
                showAlert("Validation Error", Alert.AlertType.WARNING, "Please enter valid positive numeric values." );
                return;
            }
            SupplyRawMilk record = new SupplyRawMilk(User.loggedInUserId,qty,fat,date);
            supplyRawMilkList.add(record);
            FileManager.appendObject("MilkSupply.bin",record);

            submitMilkStatusLabel.setText("Supply info saved");
            supplyRawMilkTV.getItems().add(record);
            showAlert("Success", Alert.AlertType.INFORMATION, "Raw milk supply recorded successfully." );
            clear();
        } catch (NumberFormatException e) {
            showAlert("Input Error", Alert.AlertType.WARNING, "Please enter valid numeric values." );
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "An error occurred while saving milk supply.");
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
        milkQuantityTF.clear();
        fatPercentageTF.clear();
        milkSupplyDateDP.setValue(null);
    }
}
