package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.QualityTest;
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

public class DailyCollectionTotalController {
    @javafx.fxml.FXML
    private Label avgFatPercentageLabel;
    @javafx.fxml.FXML
    private Label avgPhLabel;
    @javafx.fxml.FXML
    private Label totalCollectedMilkLitersLabel;
    @javafx.fxml.FXML
    private DatePicker summaryDateDP;

    @javafx.fxml.FXML
    public void initialize(){
        summaryDateDP.setValue(LocalDate.now());
    }

    @javafx.fxml.FXML
    public void generateCollectionSummaryOA(ActionEvent actionEvent) {
        LocalDate selectedDate = summaryDateDP.getValue();
        if (selectedDate == null){
            showAlert("Input Error",Alert.AlertType.WARNING, "Please select a date");
        }

        ArrayList<RecordMilkEntry> entries = FileManager.readAllObjects("MilkCollection.bin");
        ArrayList<QualityTest> tests = FileManager.readAllObjects("QualityTest.bin");

        double totalLiters = 0;
        double sumFat = 0;
        int entryCount = 0;

        for ( RecordMilkEntry e : entries){
            if (e.getEntryDate().equals(selectedDate)){
               totalLiters += e.getMilkWeight();
               sumFat += e.getFatPercentage();
               entryCount++;
            }
        }

        double sumPh = 0;
        int testCount = 0;

        for ( QualityTest t : tests){
            if (t.getTestDate().equals(selectedDate)){
                sumFat += t.getPhLevel();
                testCount++;
            }
        }
        double avgFat = entryCount > 0 ? (sumFat / entryCount) : 0.0;
        double avgPh = testCount > 0 ? (sumPh / testCount) : 0.0;

        totalCollectedMilkLitersLabel.setText(String.format("Total Collected Milk : %.2f Liters", totalLiters));
        avgFatPercentageLabel.setText(String.format("Average Fat Percentage : %.2f%%", avgFat));
        avgFatPercentageLabel.setText(String.format("Average pH Level : %.2f", avgPh));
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
}
