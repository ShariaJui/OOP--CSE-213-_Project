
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
import javafx.scene.control.TextField;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class QAMicrobiologyTestController {

    @FXML
    private TextField batchIdField;

    @FXML
    private ComboBox<String> microorganismComboBox;

    @FXML
    private TextField colonyCountField;

    @FXML
    private ComboBox<String> resultComboBox;

    @FXML
    private TableView<String> microbiologyTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> microorganismColumn;

    @FXML
    private TableColumn<String, String> colonyCountColumn;

    @FXML
    private TableColumn<String, String> resultColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        microorganismComboBox.setItems(
                FXCollections.observableArrayList(
                        "Total Plate Count",
                        "Coliform",
                        "E. coli",
                        "Salmonella",
                        "Yeast and Mold"
                )
        );

        resultComboBox.setItems(
                FXCollections.observableArrayList(
                        "Passed",
                        "Failed",
                        "Needs Further Testing"
                )
        );

        batchIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        microorganismColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        colonyCountColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        resultColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        tableData = FXCollections.observableArrayList(
                DairyData.microbiologyTests
        );

        microbiologyTable.setItems(tableData);
    }

    @FXML
    private void saveMicrobiologyTest(ActionEvent event) {

        String batchId = batchIdField.getText().trim();
        String microorganism = microorganismComboBox.getValue();
        String colonyCountText = colonyCountField.getText().trim();
        String result = resultComboBox.getValue();

        if (batchId.isEmpty()
                || microorganism == null
                || colonyCountText.isEmpty()
                || result == null) {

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

        long colonyCount;

        try {
            colonyCount = Long.parseLong(colonyCountText);

            if (colonyCount < 0) {
                showMessage("Colony count cannot be negative.");
                return;
            }

        } catch (NumberFormatException e) {
            showMessage("Colony count must be a valid whole number.");
            return;
        }

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = batchId + "|"
                + microorganism + "|"
                + colonyCount + "|"
                + result + "|"
                + date;

        DairyData.microbiologyTests.add(record);

        FileStorage.appendRecord("microbiology_tests.csv", record);

        tableData.add(record);

        showMessage("Microbiology test saved successfully.");

        batchIdField.clear();
        microorganismComboBox.setValue(null);
        colonyCountField.clear();
        resultComboBox.setValue(null);
    }

    @FXML
    private void backToDashboard(ActionEvent event) {
        Navigation.navigate(
                (Node) event.getSource(),
                "qa-dashboard.fxml"
        );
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
