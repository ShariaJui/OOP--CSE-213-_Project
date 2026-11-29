package com.example.simulating_operations_of_a_dairy_firm;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class LoginViewController {
    @javafx.fxml.FXML
    private PasswordField enterPasswordTF;
    @javafx.fxml.FXML
    private ComboBox<String> selectUserRoleCB;
    @javafx.fxml.FXML
    private TextField enterUserIdTF;
    @javafx.fxml.FXML
    private Label loginErrorLabel;

    @javafx.fxml.FXML
    public void initialize(){
        selectUserRoleCB.getItems().addAll(
                "Dairy Farmer",
                "Milk Collection Officer",
                "Processing Plant Manager",
                "Quality Assurance Inspector",
                "Inventory and Warehouse Manager",
                "Sales and Distribution Officer",
                "Human Resources Officer",
                "Finance and Account Manager"
        );
    }

    @javafx.fxml.FXML
    public void loginOA(ActionEvent actionEvent) {
        String role = selectUserRoleCB.getValue();
        String userID = enterUserIdTF.getText().trim();
        String password = enterPasswordTF.getText().trim();

        if (role == null || userID.isEmpty() || password.isEmpty() ){
            loginErrorLabel.setText("Please Select role and enter ID & password");
            enterPasswordTF.clear();
            return;
        }
        boolean matched = false;
        File userFile = new File("data/users.txt");
        if (!userFile.exists()){
            userFile = new File("users.txt");
        }
        if (!userFile.exists()){
            try {
                java.io.FileWriter fw = new java.io.FileWriter(userFile);
                fw.write("F-101,1234,Dairy Farmer\n");
                fw.write("O-201,1234,Milk Collection Officer\n");
                fw.close();
            } catch (IOException ignored) {
            }
        }
        try (BufferedReader br = new BufferedReader(new FileReader(userFile))){
            String line;
            while ((line=br.readLine()) != null){
                String[] parts = line.split(",");
                if (parts.length == 3 && parts[0].trim().equals(userID) && parts[1].trim().equals(password) && parts[2].trim().equals(role)){
                    matched = true;
                    break;
                }
            }
        } catch (IOException e) {
            loginErrorLabel.setText("Error reading users.txt file.");
            return;
        }
        if (!matched){
            showAlert("Login Error",Alert.AlertType.ERROR, "Incorrect ID, Password, or Role");
            enterPasswordTF.clear();
            return;
        }
        User.loggedInUserId = userID;
        User.loggedInUserRole = role;

        String fxmlPath = "";
        String title = "";
        if (role.equals("Dairy Farmer")){
            fxmlPath = "/com/example/simulating_operations_of_a_dairy_firm/mst_sharia_khoda_jui_2312675_fxml-views/DairyFarmerDashboard.fxml";
            title = "Dairy Farmer Dashboard";
        } else if (role.equals("Milk Collection Officer")){
            fxmlPath = "/com/example/simulating_operations_of_a_dairy_firm/mst_sharia_khoda_jui_2312675_fxml-views/MilkCollectionOfficerDashboard.fxml";
            title = "Milk Collection Officer Dashboard";
        } else {
            loginErrorLabel.setText("Dashboard not linked for "+ role);
            return;
        }
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlPath));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e){
            showAlert("Navigation Error",Alert.AlertType.ERROR,"Unable to load dashboard");
        }
    }
    private void showAlert(String title, Alert.AlertType alertType, String message){
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
