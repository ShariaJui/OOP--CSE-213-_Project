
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

public class QANonConformanceController {

    @FXML
    private TextField batchIdField;

    @FXML
    private TextArea issueArea;

    @FXML
    private ComboBox<String> severityComboBox;

    @FXML
    private TextArea correctiveActionArea;

    @FXML
    private TableView<String> nonConformanceTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> issueColumn;

    @FXML
    private TableColumn<String, String> severityColumn;

    @FXML
    private TableColumn<String, String> correctiveActionColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        severityComboBox.setItems(
                FXCollections.observableArrayList(
                        "Minor",
                        "Major",
                        "Critical"
                )
        );

        batchIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        issueColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        severityColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        correctiveActionColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        tableData = FXCollections.observableArrayList(
                DairyData.nonConformanceReports
        );

        nonConformanceTable.setItems(tableData);
    }

    @FXML
    private void saveNonConformance(ActionEvent event) {

        String batchId = batchIdField.getText().trim();
        String issue = issueArea.getText().trim();
        String severity = severityComboBox.getValue();
        String correctiveAction = correctiveActionArea.getText().trim();

        if (batchId.isEmpty()
                || issue.isEmpty()
                || severity == null
                || correctiveAction.isEmpty()) {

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

        // Protect the pipe-separated record structure.
        issue = cleanField(issue);
        correctiveAction = cleanField(correctiveAction);

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = batchId + "|"
                + issue + "|"
                + severity + "|"
                + correctiveAction + "|"
                + date;

        DairyData.nonConformanceReports.add(record);

        FileStorage.appendRecord("non_conformance.csv", record);

        tableData.add(record);

        showMessage("Non-conformance report saved successfully.");

        batchIdField.clear();
        issueArea.clear();
        severityComboBox.setValue(null);
        correctiveActionArea.clear();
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
