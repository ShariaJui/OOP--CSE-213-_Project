package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.QualityTest;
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

public class QualityTestController {
    @javafx.fxml.FXML
    private TextField farmerOrBatchIdTF;
    @javafx.fxml.FXML
    private TextField phLevelTF;
    @javafx.fxml.FXML
    private ComboBox<String> purityStatusCB;
    @javafx.fxml.FXML
    private Label qualityTestStatusLabel;

    ArrayList<QualityTest> qualityTests;


    @javafx.fxml.FXML
    public void initialize(){
        qualityTests = FileManager.readAllObjects("QualityTest.bin");
        purityStatusCB.getItems().addAll("Pass", "Fail");
    }

    @javafx.fxml.FXML
    public void submitQualityTestResultsOA(ActionEvent actionEvent) {
        String id = farmerOrBatchIdTF.getText().trim();
        String phText = phLevelTF.getText().trim();
        String purity = purityStatusCB.getValue();

        if (id.isEmpty() || phText.isEmpty() || purity == null ){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please fill in all fields." );
            return;
        }
        try {
            double ph = Double.parseDouble(phText);
            if (ph < 0 || ph > 14 ){
                showAlert("Validation Error", Alert.AlertType.WARNING, "pH level must be between 0 and 14." );
                return;
            }
            QualityTest test = new QualityTest(id, ph, purity, LocalDate.now());
            qualityTests.add(test);
            FileManager.appendObject("QualityTest.bin",test);

            qualityTestStatusLabel.setText("Test Results saved");
            showAlert("Success", Alert.AlertType.INFORMATION, "Sample quality test results logged successfully." );
            clear();
        } catch (NumberFormatException e) {
            showAlert("Input Error", Alert.AlertType.WARNING, "pH Level must be numeric." );
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "Unable to save quality test.");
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
        farmerOrBatchIdTF.clear();
        phLevelTF.clear();
        purityStatusCB.setValue(null);
    }
}
