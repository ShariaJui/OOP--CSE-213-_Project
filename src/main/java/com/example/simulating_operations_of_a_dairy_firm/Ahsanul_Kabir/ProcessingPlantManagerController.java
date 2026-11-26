
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;

public class ProcessingPlantManagerController {

    @FXML
    private void openCreateBatch(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "manager_create_batch.fxml");
    }

    @FXML
    private void openPasteurization(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "manager_pasteurization.fxml");
    }

    @FXML
    private void openQualityApproval(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "manager_quality_approval.fxml");
    }

    @FXML
    private void openShiftAssignment(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "manager_shift_assignment.fxml");
    }

    @FXML
    private void openPackaging(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "manager_packaging.fxml");
    }

    @FXML
    private void openBreakdown(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "manager_breakdown.fxml");
    }

    @FXML
    private void openProductionHistory(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "manager_production_history.fxml");
    }

    @FXML
    private void openSanitation(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "manager_sanitation.fxml");
    }

    @FXML
    private void backToRoleSelection(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "role-selection.fxml");
    }
}
