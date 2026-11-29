package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.MaintenanceIssue;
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

public class MaintenanceIssueController {
    @javafx.fxml.FXML
    private ComboBox<String> selectEquipmentCB;
    @javafx.fxml.FXML
    private TextArea issueDescriptionTA;
    @javafx.fxml.FXML
    private Label issueSubmitStatusLabel;

    ArrayList<MaintenanceIssue> maintenanceIssues;


    @javafx.fxml.FXML
    public void initialize(){
        maintenanceIssues = FileManager.readAllObjects("MaintenanceIssue.bin");
        selectEquipmentCB.getItems().addAll("Weighing Scale", "Bulk Storage Tank", "Milk Chiller", "Lactoscan Tester");
    }


    @javafx.fxml.FXML
    public void submitMaintenanceIssueOA(ActionEvent actionEvent) {
        String equipment = selectEquipmentCB.getValue();
        String desc = issueDescriptionTA.getText().trim();


        if (equipment == null || desc.isEmpty()){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please select equipment and describe the problem." );
            return;
        }
        try {
            MaintenanceIssue issue = new MaintenanceIssue(equipment, desc, LocalDate.now(), "Open Ticket");
            maintenanceIssues.add(issue);
            FileManager.appendObject("LoanRequest.bin",issue);

            issueSubmitStatusLabel.setText("Technical Team Alerted");
            showAlert("Success", Alert.AlertType.INFORMATION, "Technical team has been alerted " );
            clear();
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "Unable to submit maintenance issue.");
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
        issueDescriptionTA.clear();
        selectEquipmentCB.setValue(null);
    }
}
