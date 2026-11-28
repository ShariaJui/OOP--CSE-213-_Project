package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;

import com.example.simulating_operations_of_a_dairy_firm.User;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.ReportHealthConcern;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class ReportHealthConcernController {
    @javafx.fxml.FXML
    private TextField sickCattleCountTF;
    @javafx.fxml.FXML
    private ComboBox<String> urgencyLevelCB;
    @javafx.fxml.FXML
    private Label healthConcernStatusLabel;
    @javafx.fxml.FXML
    private TextField symptomsTF;

    ArrayList<ReportHealthConcern> healthConcerns;

    @javafx.fxml.FXML
    public void initialize(){
        healthConcerns = FileManager.readAllObjects("HealthConcern.bin");
        urgencyLevelCB.getItems().addAll("Low", "Mid", "High");
    }

    @javafx.fxml.FXML
    public void submitHealthReportOA(ActionEvent actionEvent) {
        String urgency = urgencyLevelCB.getValue();
        String countText = sickCattleCountTF.getText().trim();
        String symptoms = symptomsTF.getText().trim();

        if (urgency == null || countText.isEmpty() || symptoms.isEmpty()){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please fill in all fields." );
            return;
        }
        try {
            int count = Integer.parseInt(countText);
            if (count <= 0){
                showAlert("Validation Error", Alert.AlertType.WARNING, "Sick Cattle count must be positive." );
                return;
            }

            ReportHealthConcern report = new ReportHealthConcern(User.loggedInUserId, count, urgency, symptoms);
            healthConcerns.add(report);
            FileManager.appendObject("HealthConcern.bin",report);

            healthConcernStatusLabel.setText("Notified");
            showAlert("Success", Alert.AlertType.INFORMATION, "The firm has been notified about the herd health concern." );
            clear();
        } catch (NumberFormatException e) {
            showAlert("Input Error", Alert.AlertType.WARNING, "Cattle count must be numeric ." );
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "An error occurred while saving the health report.");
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
        sickCattleCountTF.clear();
        urgencyLevelCB.setValue(null);
        symptomsTF.clear();
    }
}
