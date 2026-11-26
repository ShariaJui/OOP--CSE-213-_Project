
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class QAReinspectionController {

    @FXML
    private TextField batchIdField;

    @FXML
    private TextArea originalIssueArea;

    @FXML
    private TextArea findingsArea;

    @FXML
    private ComboBox<String> resolutionComboBox;

    @FXML
    private TextField inspectorIdField;

    @FXML
    private TableView<String> reinspectionTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> originalIssueColumn;

    @FXML
    private TableColumn<String, String> findingsColumn;

    @FXML
    private TableColumn<String, String> resolutionColumn;

    @FXML
    private TableColumn<String, String> inspectorIdColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        resolutionComboBox.setItems(
                FXCollections.observableArrayList(
                        "Resolved",
                        "Partially Resolved",
                        "Not Resolved",
                        "Requires Further Inspection"
                )
        );

        batchIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        originalIssueColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        findingsColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        resolutionColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        inspectorIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 5)));

        tableData = FXCollections.observableArrayList(
                DairyData.reinspectionRecords
        );

        reinspectionTable.setItems(tableData);
    }

    @FXML
    private void saveReinspection(ActionEvent event) {

        String batchId = batchIdField.getText().trim();
        String originalIssue = originalIssueArea.getText().trim();
        String findings = findingsArea.getText().trim();
        String resolution = resolutionComboBox.getValue();
        String inspectorId = inspectorIdField.getText().trim();

        if (batchId.isEmpty()
                || originalIssue.isEmpty()
                || findings.isEmpty()
                || resolution == null
                || inspectorId.isEmpty()) {

            showMessage("Please complete all fields.");
            return;
        }

        boolean batchExists = false;

        for (String batch : DairyData.batches) {
            if (getField(batch, 0).equalsIgnoreCase(batchId)) {
                batchExists = true;
                break;
            }
        }

        if (!batchExists) {
            showMessage("Batch ID not found. Enter an existing batch ID.");
            return;
        }

        originalIssue = cleanField(originalIssue);
        findings = cleanField(findings);
        inspectorId = cleanField(inspectorId);

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = batchId + "|"
                + originalIssue + "|"
                + findings + "|"
                + resolution + "|"
                + inspectorId + "|"
                + date;

        DairyData.reinspectionRecords.add(record);

        FileStorage.appendRecord("reinspection.csv", record);

        tableData.add(record);

        showMessage("Reinspection result saved successfully.");

        batchIdField.clear();
        originalIssueArea.clear();
        findingsArea.clear();
        resolutionComboBox.setValue(null);
        inspectorIdField.clear();
    }

    @FXML
    private void backToDashboard(ActionEvent event) {

        Navigation.navigate(
                (Node) event.getSource(),
                "qa-dashboard.fxml"
        );
    }

    private String cleanField(String value) {
        return value.replace("|", "/")
                .replace("\n", " ")
                .replace("\r", " ");
    }

    private String getField(String record, int index) {

        String[] fields = record.split("\\|", -1);

        if (index >= 0 && index < fields.length) {
            return fields[index];
        }

        return "";
    }

    private void showMessage(String message) {
        statusLabel.setText(message);
    }
}
