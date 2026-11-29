package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.RecordRejectedBatch;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class RecordRejectedBatchController {
    @javafx.fxml.FXML
    private TextField rejectedVolumeFieldTF;
    @javafx.fxml.FXML
    private Label rejectionStatusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> rejectionReasonCB;
    @javafx.fxml.FXML
    private ComboBox<String> rejectedFarmerIdCB;

    ArrayList<RecordRejectedBatch> recordRejectedBatches;

    @javafx.fxml.FXML
    public void initialize(){
        recordRejectedBatches = FileManager.readAllObjects("RejectedBatch.bin");
        rejectedFarmerIdCB.getItems().addAll("F-101", "F-102", "F-103", "F-104");
        rejectionReasonCB.getItems().addAll("High Acidity", "Water Adulteration", "High Temperature", "Abnormal Odor");
    }

    @javafx.fxml.FXML
    public void logRejectionOA(ActionEvent actionEvent) {
        String farmerId = rejectedFarmerIdCB.getValue();
        String volText = rejectedVolumeFieldTF.getText().trim();
        String reason = rejectionReasonCB.getValue();

        if (farmerId.isEmpty() || volText.isEmpty() || reason == null ){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please fill in all fields." );
            return;
        }
        try {
            double volume = Double.parseDouble(volText);
            if (volume <= 0 ){
                showAlert("Validation Error", Alert.AlertType.WARNING, "Rejected volume must be positive" );
                return;
            }
            RecordRejectedBatch batch = new RecordRejectedBatch(farmerId, volume, reason, LocalDate.now());
            recordRejectedBatches.add(batch);
            FileManager.appendObject("RejectedBatch.bin",batch);

            rejectionStatusLabel.setText("Rejection Logged");
            showAlert("Success", Alert.AlertType.INFORMATION, "Rejected milk batch logged successfully." );
            clear();
        } catch (NumberFormatException e) {
            showAlert("Input Error", Alert.AlertType.WARNING, "Volume must be numeric." );
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "Unable to log rejected batch.");
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardOnAction(ActionEvent actionEvent)  throws IOException {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_dairy_firm/mst_sharia_khoda_jui_2312675_fxml-views/MilkCollectionOfficerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Milk Collection Officer Dashboard");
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
        rejectedFarmerIdCB.setValue(null);
        rejectedVolumeFieldTF.clear();
        rejectionReasonCB.setValue(null);
    }
}
