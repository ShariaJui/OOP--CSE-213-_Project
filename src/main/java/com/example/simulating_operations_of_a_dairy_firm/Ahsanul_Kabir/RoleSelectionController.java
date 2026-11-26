
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class RoleSelectionController {

    @FXML
    private void openManagerDashboard(ActionEvent event) {
        Navigation.navigate(
                (javafx.scene.Node) event.getSource(),
                "manager-dashboard.fxml"
        );
    }

    @FXML
    private void openQADashboard(ActionEvent event) {
        Navigation.navigate(
                (javafx.scene.Node) event.getSource(),
                "qa-dashboard.fxml"
        );
    }
}
