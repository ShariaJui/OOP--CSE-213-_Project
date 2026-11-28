package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;
import com.example.simulating_operations_of_a_dairy_firm.User;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.UpdateFarmDetails;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;


public class UpdateFarmDetailsController {
    @javafx.fxml.FXML
    private TextField farmAddressTF;
    @javafx.fxml.FXML
    private TextField phoneNoTF;
    @javafx.fxml.FXML
    private TextField bankAccountTF;
    @javafx.fxml.FXML
    private Label updateProfileStatusLabel;

    ArrayList<UpdateFarmDetails> farmProfiles;

    @javafx.fxml.FXML
    public void initialize(){
        farmProfiles = FileManager.readAllObjects("FarmerProfile.bin");

        for (UpdateFarmDetails profile : farmProfiles){
            if (profile.getFarmerId().equals(User.loggedInUserId)) {
                farmAddressTF.setText(profile.getFarmaddress());
                phoneNoTF.setText(profile.getPhoneNumber());
                bankAccountTF.setText(profile.getBankAccountNo());
                return;
            }
        }
        farmAddressTF.setText("Savar,Dhaka");
        phoneNoTF.setText("01777788888");
        bankAccountTF.setText("DBBL-2312786");
    }

    @javafx.fxml.FXML
    public void saveChangesOA(ActionEvent actionEvent) {
        String address = farmAddressTF.getText().trim();
        String phone = phoneNoTF.getText().trim();
        String bank = bankAccountTF.getText().trim();

        if (address.isEmpty() || phone.isEmpty() || bank.isEmpty()){
            showAlert("Input Error", Alert.AlertType.WARNING, "Required fields cannot be left blank." );
            return;
        }
        try {

            for (int i = 0; i < farmProfiles.size(); i++)
                if (farmProfiles.get(i).getFarmerId().equals(User.loggedInUserId)) {
                    farmProfiles.remove(i);
                    break;
                }
            UpdateFarmDetails updated = new UpdateFarmDetails(User.loggedInUserId,address,phone,bank);
            farmProfiles.add(updated);
            FileManager.overwriteAllObjects("FarmerProfile.bin",farmProfiles);

            updateProfileStatusLabel.setText("Profile Updated.");
            showAlert("Success", Alert.AlertType.INFORMATION, "Firm & bank details updated successfully." );
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "Unable to update profile.");
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardOnAction(ActionEvent actionEvent)  throws IOException {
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
}
