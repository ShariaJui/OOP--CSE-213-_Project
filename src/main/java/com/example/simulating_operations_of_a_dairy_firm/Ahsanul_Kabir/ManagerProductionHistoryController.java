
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

public class ManagerProductionHistoryController {

    @FXML
    private TextField batchIdField;

    @FXML
    private TextField quantityField;

    @FXML
    private ComboBox<String> productComboBox;

    @FXML
    private TextArea remarksArea;

    @FXML
    private TableView<String> productionTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> productColumn;

    @FXML
    private TableColumn<String, String> quantityColumn;

    @FXML
    private TableColumn<String, String> remarksColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        productComboBox.setItems(
                FXCollections.observableArrayList(
                        "Whole Milk",
                        "Skimmed Milk",
                        "Yogurt",
                        "Butter",
                        "Cheese",
                        "Cream"
                )
        );

        batchIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        productColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        quantityColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        remarksColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        tableData = FXCollections.observableArrayList(
                DairyData.productionHistory
        );

        productionTable.setItems(tableData);
    }

    @FXML
    private void saveProduction(ActionEvent event) {

        String batchId = batchIdField.getText().trim();
        String product = productComboBox.getValue();
        String quantityText = quantityField.getText().trim();
        String remarks = remarksArea.getText().trim();

        if (batchId.isEmpty() || product == null || quantityText.isEmpty()) {
            showMessage("Please enter the batch ID, product and quantity.");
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

        double quantity;

        try {
            quantity = Double.parseDouble(quantityText);

            if (!Double.isFinite(quantity) || quantity <= 0) {
                showMessage("Quantity must be a positive number.");
                return;
            }

        } catch (NumberFormatException e) {
            showMessage("Please enter a valid numeric quantity.");
            return;
        }

        // Do not allow the pipe character to break the stored record.
        remarks = remarks.replace("|", "/")
                .replace("\n", " ");

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = batchId + "|"
                + product + "|"
                + quantity + "|"
                + remarks + "|"
                + date;

        DairyData.productionHistory.add(record);

        FileStorage.appendRecord("production_history.csv", record);

        tableData.add(record);

        showMessage("Production history saved successfully.");

        batchIdField.clear();
        productComboBox.setValue(null);
        quantityField.clear();
        remarksArea.clear();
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
