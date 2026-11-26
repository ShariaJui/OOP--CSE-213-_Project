
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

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
import javafx.beans.property.SimpleStringProperty;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ManagerPackagingController {

    @FXML
    private TextField batchIdField;

    @FXML
    private ComboBox<String> packagingTypeComboBox;

    @FXML
    private TextField packageCountField;

    @FXML
    private TableView<String> packagingTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> packagingTypeColumn;

    @FXML
    private TableColumn<String, String> packageCountColumn;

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

        batchIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        packagingTypeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        packageCountColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        tableData = FXCollections.observableArrayList(
                DairyData.packagingRecords
        );

        packagingTable.setItems(tableData);
    }

    @FXML
    private void savePackaging(ActionEvent event) {

        String batchId = batchIdField.getText().trim();
        String packagingType = packagingTypeComboBox.getValue();
        String packageCountText = packageCountField.getText().trim();

        if (batchId.isEmpty()
                || packagingType == null
                || packageCountText.isEmpty()) {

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
            showMessage("Batch ID not found. Please enter an existing batch ID.");
            return;
        }

        int packageCount;

        try {
            packageCount = Integer.parseInt(packageCountText);

            if (packageCount <= 0) {
                showMessage("Package count must be greater than zero.");
                return;
            }

        } catch (NumberFormatException e) {
            showMessage("Package count must be a valid whole number.");
            return;
        }

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = batchId + "|"
                + packagingType + "|"
                + packageCount + "|"
                + date;

        DairyData.packagingRecords.add(record);

        FileStorage.appendRecord("packaging.csv", record);

        tableData.add(record);

        showMessage("Packaging details saved successfully.");

        batchIdField.clear();
        packagingTypeComboBox.setValue(null);
        packageCountField.clear();
    }

    @FXML
    private void backToDashboard(ActionEvent event) {
        Navigation.navigate(
                (Node) event.getSource(),
                "manager-dashboard.fxml"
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
