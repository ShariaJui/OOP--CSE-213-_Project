package com.example.simulating_operations_of_a_dairy_firm;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginViewController {
    @javafx.fxml.FXML
    private PasswordField enterPasswordTF;
    @javafx.fxml.FXML
    private ComboBox selectUserRoleCB;
    @javafx.fxml.FXML
    private TextField enterUserIdTF;
    @javafx.fxml.FXML
    private Label loginErrorLabel;

    @javafx.fxml.FXML
    public void loginOA(ActionEvent actionEvent) {
    }
}
