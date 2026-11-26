
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.Node;

public class BaseGoalController {

    @FXML
    protected Label statusLabel;

    protected void showStatus(String message) {
        if (statusLabel != null) {
            statusLabel.setText(message);
        }
    }

    @FXML
    public void handleSave() {
        showStatus("Information saved successfully.");
    }

    @FXML
    public void handleConfirm() {
        showStatus("Information confirmed successfully.");
    }

    @FXML
    public void handleDone() {
        showStatus("Task completed successfully.");
    }

    protected void goTo(Node node, String screen) {
        try {
            Navigation.navigate(node, screen);
        } catch (Exception e) {
            showStatus("Unable to open screen: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void backToDashboard(javafx.event.ActionEvent event) {
        // Override this method in a specific goal controller
        // when it needs to return to a particular dashboard.
    }
}
