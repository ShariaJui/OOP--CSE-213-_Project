package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;
import com.example.simulating_operations_of_a_dairy_firm.User;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class DairyFarmerDashboardController {
    @javafx.fxml.FXML
    private Label DairyFarmerPortalLabel;
    @javafx.fxml.FXML
    private Label welcomeFarmerLabel;

    @javafx.fxml.FXML
    public void initialize(){
        welcomeFarmerLabel.setText("Welcome, Farmer ("+ User.loggedInUserId + ")");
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
    public void updateFarmDetailsOA(ActionEvent actionEvent) {
            openGoalScene(actionEvent, "UpdateFarmDetails.fxml","Update Farm Details");
    }

    @javafx.fxml.FXML
    public void reportHealthConcernOA(ActionEvent actionEvent) {
            openGoalScene(actionEvent, "ReportHealthConcern.fxml","Report Herd Health Concern ");
    }

    @javafx.fxml.FXML
    public void loanRequestOA(ActionEvent actionEvent) {
            openGoalScene(actionEvent, "LoanRequest.fxml","Request Loan/Advance");
    }

    @Deprecated
    public void logoutOA(ActionEvent actionEvent) throws IOException {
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
    public void orderCattleFeedOA(ActionEvent actionEvent) {
            openGoalScene(actionEvent, "OrderCattleFeed.fxml","Order Cattle Feed");
    }

    @javafx.fxml.FXML
    public void collectionSeheduleOA(ActionEvent actionEvent) {
            openGoalScene(actionEvent, "CollectionSchedule.fxml","View Collection Schedule");
    }

    @javafx.fxml.FXML
    public void supplyRawMilkOA(ActionEvent actionEvent) {
            openGoalScene(actionEvent, "SupplyRawMilk.fxml","Supply Raw Milk");
    }

    @javafx.fxml.FXML
    public void qualityFeedbackOA(ActionEvent actionEvent) {
            openGoalScene(actionEvent, "QualityFeedback.fxml","Submit Quality Feedback");
    }

    @javafx.fxml.FXML
    public void paymentHistoryOA(ActionEvent actionEvent) {
            openGoalScene(actionEvent, "PaymentHistory.fxml","View Daily Payment History");
    }

    @javafx.fxml.FXML
    public void logoutDairyFarmerOA(ActionEvent actionEvent)  throws IOException {
        try {
            User.loggedInUserId = "";
            User.loggedInUserRole = "";
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_dairy_firm/LoginView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Dairy Firm Login");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            showAlert("Navigation Error", Alert.AlertType.ERROR, "Unable to logout");
        }

    }
    private void showAlert(String title, Alert.AlertType alertType, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
