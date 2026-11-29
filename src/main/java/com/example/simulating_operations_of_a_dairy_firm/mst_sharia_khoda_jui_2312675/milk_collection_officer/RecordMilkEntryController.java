package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.RecordMilkEntry;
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

public class RecordMilkEntryController {
    @javafx.fxml.FXML
    private TextField millWeightTF;
    @javafx.fxml.FXML
    private TextField temperatureTF;
    @javafx.fxml.FXML
    private Label milkEntryStatusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> selectFarmerIdCB;
    @javafx.fxml.FXML
    private TextField fatPercentageTF;

    ArrayList<RecordMilkEntry> milkEntryArrayList;

    @javafx.fxml.FXML
    public void initialize(){
        milkEntryArrayList = FileManager.readAllObjects("MilkCollection.bin");
        selectFarmerIdCB.getItems().addAll("F-101", "F-102", "F-103", "F-104");
    }

    @javafx.fxml.FXML
    public void saveMilkEntryOA(ActionEvent actionEvent) {
        String farmerId = selectFarmerIdCB.getValue();
        String weightText = millWeightTF.getText().trim();
        String tempText = temperatureTF.getText().trim();
        String fatText = fatPercentageTF.getText().trim();

        if (weightText.isEmpty() || tempText.isEmpty() || farmerId == null || fatText.isEmpty() ){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please fill in all fields." );
            return;
        }
        try {
            double weight = Double.parseDouble(weightText);
            double temp = Double.parseDouble(tempText);
            double fat = Double.parseDouble(fatText);
            if (weight <= 0 || temp < 0 || temp > 45 || fat <= 0 || fat > 15){
                showAlert("Validation Error", Alert.AlertType.WARNING, "Values are outside realistic limits." );
                return;
            }
            RecordMilkEntry entry = new RecordMilkEntry(farmerId, weight, temp, fat, LocalDate.now(), false);
            milkEntryArrayList.add(entry);
            FileManager.appendObject("MilkCollection.bin",entry);

            milkEntryStatusLabel.setText("Record saved");
            showAlert("Success", Alert.AlertType.INFORMATION, "Record saved successfully." );
            clear();
        } catch (NumberFormatException e) {
            showAlert("Input Error", Alert.AlertType.WARNING, "Weight, temperature and fat numeric." );
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "Unable to save milk collection entry.");
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardOnAction(ActionEvent actionEvent) throws IOException {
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
        millWeightTF.clear();
        temperatureTF.clear();
        fatPercentageTF.clear();
        selectFarmerIdCB.setValue(null);
    }
}
