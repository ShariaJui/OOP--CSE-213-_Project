
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;

public class QAInspectorController {

    @FXML
    private void openChemicalAnalysis(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "qa_chemical_analysis.fxml");
    }

    @FXML
    private void openMicrobiologyTest(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "qa_microbiology_test.fxml");
    }

    @FXML
    private void openNonConformance(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "qa_non_conformance_report.fxml");
    }

    @FXML
    private void openPackagingIntegrity(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "qa_packaging_integrity.fxml");
    }

    @FXML
    private void openHygieneTicket(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "qa_hygiene_ticket.fxml");
    }

    @FXML
    private void openReinspection(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "qa_reinspection.fxml");
    }

    @FXML
    private void openRejectedBatchLog(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "qa_rejected_batch_log.fxml");
    }

    @FXML
    private void openWeeklySummary(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "qa_weekly_quality_summary.fxml");
    }

    @FXML
    private void backToRoleSelection(ActionEvent event) {
        Navigation.navigate((Node) event.getSource(), "role-selection.fxml");
    }
}
