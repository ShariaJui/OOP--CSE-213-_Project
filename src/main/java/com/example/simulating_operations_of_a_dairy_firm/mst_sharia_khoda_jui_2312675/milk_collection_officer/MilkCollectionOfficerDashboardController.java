package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;
import com.example.simulating_operations_of_a_dairy_firm.User;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class MilkCollectionOfficerDashboardController {
    @javafx.fxml.FXML
    private Label welcomeMilkCollectionOfficer;
    @javafx.fxml.FXML
    private Label milkCollectionOfficerDashboardLabel;

    @javafx.fxml.FXML
    public void initialize(){
        welcomeMilkCollectionOfficer.setText("Welcome, Officer ("+ User.loggedInUserId + ")");
    }

    private void openGoalScene(ActionEvent actionEvent, String fxmlFileName, String title){
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(
                    "/com/example/simulating_operations_of_a_dairy_firm/mst_sharia_khoda_jui_2312675_fxml-views/"+ fxmlFileName
            ));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            showAlert("Navigation Error", Alert.AlertType.ERROR, "Unable to load" + fxmlFileName);
        }

    }

    @javafx.fxml.FXML
    public void issueReceiptOA(ActionEvent actionEvent) {
        openGoalScene(actionEvent, "IssueReceipt.fxml","Log Sample Quality Test");
    }

    @javafx.fxml.FXML
    public void qualityTestOA(ActionEvent actionEvent) {
        openGoalScene(actionEvent, "QualityTest.fxml","Issue Farmer Receipt");
    }

    @javafx.fxml.FXML
    public void recordRejectedBatchOA(ActionEvent actionEvent) {
        openGoalScene(actionEvent, "RecordRejectedBatch.fxml","Record Rejected Batch");
    }

    @javafx.fxml.FXML
    public void maintenanceIssueOA(ActionEvent actionEvent) {
        openGoalScene(actionEvent, "MaintenanceIssue.fxml","Log Equipment Maintenance Issue");
    }

    @javafx.fxml.FXML
    public void logoutMilkCollectionOfficerOA(ActionEvent actionEvent) throws IOException {
        try {
            User.loggedInUserId = "";
            User.loggedInUserRole = "";
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_dairy_firm/LoginView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Dairy Firm Login");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e){
            showAlert("Navigation Error",Alert.AlertType.ERROR,"Unable to logout");
        }
    }

    @javafx.fxml.FXML
    public void updateStorageTankOA(ActionEvent actionEvent) {
        openGoalScene(actionEvent, "UpdateStorageTank.fxml","Update Storage Tank Status");
    }

    @javafx.fxml.FXML
    public void dailyTotalCollectionOA(ActionEvent actionEvent) {
        openGoalScene(actionEvent, "DailyCollectionTotal.fxml","View Total Daily Collection");
    }

    @javafx.fxml.FXML
    public void recordMilkEntryOA(ActionEvent actionEvent) {
        openGoalScene(actionEvent, "RecordMilkEntry.fxml","Record Farmer Milk Entry");
    }

    @javafx.fxml.FXML
    public void scheduleTruckOA(ActionEvent actionEvent) {
        openGoalScene(actionEvent, "ScheduleRouteTruck.fxml","Schedule Daily Route Truck");
    }

    private void showAlert(String title, Alert.AlertType alertType, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
