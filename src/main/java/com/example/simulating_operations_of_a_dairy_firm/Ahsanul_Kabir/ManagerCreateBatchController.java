
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.beans.property.ReadOnlyStringWrapper;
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

public class ManagerCreateBatchController {

    @FXML
    private ComboBox<String> tankComboBox;

    @FXML
    private ComboBox<String> productComboBox;

    @FXML
    private TextField quantityField;

    @FXML
    private TableView<String> batchTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> tankColumn;

    @FXML
    private TableColumn<String, String> productColumn;

    @FXML
    private TableColumn<String, String> quantityColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        // Sample raw milk tanks
        tankComboBox.setItems(FXCollections.observableArrayList(
                "Tank 1",
                "Tank 2",
                "Tank 3",
                "Tank 4"
        ));

        // Available dairy products
        productComboBox.setItems(FXCollections.observableArrayList(
                "Whole Milk",
                "Skimmed Milk",
                "Yogurt",
                "Butter",
                "Cheese",
                "Cream"
        ));

        // Connect TableView columns to stored record fields
        batchIdColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 0)));

        tankColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 1)));

        productColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 2)));

        quantityColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 3)));

        dateColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 4)));

        // Load records from the ArrayList into the TableView
        tableData = FXCollections.observableArrayList(DairyData.batches);
        batchTable.setItems(tableData);
    }

    @FXML
    private void saveBatch(ActionEvent event) {

        String tank = tankComboBox.getValue();
        String product = productComboBox.getValue();
        String quantityText = quantityField.getText().trim();

        if (tank == null || product == null || quantityText.isEmpty()) {
            statusLabel.setText("Please complete all fields.");
            return;
        }

        double quantity;

        try {
            quantity = Double.parseDouble(quantityText);

            if (quantity <= 0) {
                statusLabel.setText("Quantity must be greater than zero.");
                return;
            }

        } catch (NumberFormatException e) {
            statusLabel.setText("Please enter a valid numeric quantity.");
            return;
        }

        String batchId = "BATCH-" +
                LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")
                );

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        // Store fields separated by | so they can be read into TableView columns
        String record = batchId + "|" +
                tank + "|" +
                product + "|" +
                quantity + "|" +
                date;

        // Add record to the ArrayList
        DairyData.batches.add(record);

        // Add record to the CSV data file
        FileStorage.appendRecord("batches.csv", record);

        // Refresh the TableView
        tableData.add(record);

        statusLabel.setText("Batch created successfully. Batch ID: " + batchId);

        // Clear the input fields
        tankComboBox.setValue(null);
        productComboBox.setValue(null);
        quantityField.clear();
    }

    private String getField(String record, int index) {
        String[] fields = record.split("\\|", -1);

        if (index < fields.length) {
            return fields[index];
        }

        return "";
    }

    @FXML
    private void backToDashboard(ActionEvent event) {
        Navigation.navigate(
                (Node) event.getSource(),
                "manager-dashboard.fxml"
        );
    }
}
