package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.UpdateStorageTank;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class UpdateStorageTankController {
    @javafx.fxml.FXML
    private Label tankStatusLabel;
    @javafx.fxml.FXML
    private TextField tankVolumeTF;
    @javafx.fxml.FXML
    private ComboBox<String> tankIdCB;
    @javafx.fxml.FXML
    private TextField tankTemperatureTF;

    ArrayList<UpdateStorageTank> storageTanks;

    @javafx.fxml.FXML
    public void initialize(){
        storageTanks = FileManager.readAllObjects("StorageTank.bin");
        tankIdCB.getItems().addAll("TANK-01", "TANK-02", "TANK-03", "TANK-04");
    }

    @javafx.fxml.FXML
    public void updateTankStatusOA(ActionEvent actionEvent) {
        String tankId = tankIdCB.getValue();
        String volText = tankVolumeTF.getText().trim();
        String tempText = tankTemperatureTF.getText().trim();

        if (tankId == null || volText.isEmpty() || tempText.isEmpty()){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please fill in all fields." );
            return;
        }
        try {
            double vol = Double.parseDouble(volText);
            double temp = Double.parseDouble(tempText);
            if (vol < 0) {
                showAlert("Validation Error", Alert.AlertType.WARNING, "Volume cannot be negative");
                return;
            }

            for (int i = 0; i < storageTanks.size(); i++) {
                if (storageTanks.get(i).getTankId().equals(tankId)) {
                    storageTanks.remove(i);
                    break;
                }
            }
            storageTanks.add(new UpdateStorageTank(tankId,vol,temp));
            FileManager.overwriteAllObjects("StorageTank.bin",storageTanks);

            tankStatusLabel.setText("Update Successfully ");
            showAlert("Success", Alert.AlertType.INFORMATION, "Storage Tank status updated successfully" );
            clear();
        } catch (NumberFormatException e) {
            showAlert("Input Error", Alert.AlertType.WARNING, "Volume and temperature must be numeric" );
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "Unable to update storage tank");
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
        tankTemperatureTF.clear();
        tankVolumeTF.clear();
        tankIdCB.setValue(null);
    }
}
