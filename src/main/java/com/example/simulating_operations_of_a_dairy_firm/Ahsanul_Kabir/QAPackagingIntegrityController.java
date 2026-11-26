
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.fxml.FXML;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class QAPackagingIntegrityController {

    @FXML
    private TextField batchIdField;

    @FXML
    private ComboBox<String> packagingTypeComboBox;

    @FXML
    private ComboBox<String> sealConditionComboBox;

    @FXML
    private ComboBox<String> leakageComboBox;

    @FXML
    private ComboBox<String> damageComboBox;

    @FXML
    private ComboBox<String> resultComboBox;

    @FXML
    private TableView<String> integrityTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> packagingTypeColumn;

    @FXML
    private TableColumn<String, String> sealColumn;

    @FXML
    private TableColumn<String, String> leakageColumn;

    @FXML
    private TableColumn<String, String> damageColumn;

    @FXML
    private TableColumn<String, String> resultColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        packagingTypeComboBox.setItems(
                FXCollections.observableArrayList(
                        "Plastic Bottle",
                        "Glass Bottle",
                        "Carton",
                        "Plastic Pouch",
                        "Cup"
                )
        );

        sealConditionComboBox.setItems(
                FXCollections.observableArrayList(
                        "Good",
                        "Loose",
                        "Broken"
                )
        );

        leakageComboBox.setItems(
                FXCollections.observableArrayList(
                        "No Leakage",
                        "Leakage Detected"
                )
        );

        damageComboBox.setItems(
                FXCollections.observableArrayList(
                        "No Damage",
                        "Damaged"
                )
        );

        resultComboBox.setItems(
                FXCollections.observableArrayList(
                        "Passed",
                        "Failed",
                        "Needs Further Inspection"
                )
        );

        batchIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        packagingTypeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        sealColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        leakageColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        damageColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        resultColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 5)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 6)));

        tableData = FXCollections.observableArrayList(
                DairyData.packagingIntegrityTests
        );

        integrityTable.setItems(tableData);
    }

    @FXML
    private void saveIntegrityTest(ActionEvent event) {

        String batchId = batchIdField.getText().trim();
        String packagingType = packagingTypeComboBox.getValue();
        String sealCondition = sealConditionComboBox.getValue();
        String leakage = leakageComboBox.getValue();
        String damage = damageComboBox.getValue();
        String result = resultComboBox.getValue();

        if (batchId.isEmpty()
                || packagingType == null
                || sealCondition == null
                || leakage == null
                || damage == null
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

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = batchId + "|"
                + packagingType + "|"
                + sealCondition + "|"
                + leakage + "|"
                + damage + "|"
                + result + "|"
                + date;

        DairyData.packagingIntegrityTests.add(record);

        FileStorage.appendRecord("packaging_integrity.csv", record);

        tableData.add(record);

        showMessage("Packaging integrity test saved successfully.");

        batchIdField.clear();
        packagingTypeComboBox.setValue(null);
        sealConditionComboBox.setValue(null);
        leakageComboBox.setValue(null);
        damageComboBox.setValue(null);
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
