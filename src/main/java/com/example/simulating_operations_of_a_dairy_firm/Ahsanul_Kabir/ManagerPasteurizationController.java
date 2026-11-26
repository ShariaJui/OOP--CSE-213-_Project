
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ManagerPasteurizationController {

    @FXML
    private TextField batchIdField;

    @FXML
    private TextField temperatureField;

    @FXML
    private TextField holdTimeField;

    @FXML
    private TextField operatorIdField;

    @FXML
    private TableView<String> pasteurizationTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> temperatureColumn;

    @FXML
    private TableColumn<String, String> holdTimeColumn;

    @FXML
    private TableColumn<String, String> operatorColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        batchIdColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 0)));

        temperatureColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 1)));

        holdTimeColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 2)));

        operatorColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 3)));

        dateColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 4)));

        tableData = FXCollections.observableArrayList(
                DairyData.pasteurizationRecords
        );

        pasteurizationTable.setItems(tableData);
    }

    @FXML
    private void savePasteurization(ActionEvent event) {

        String batchId = batchIdField.getText().trim();
        String temperatureText = temperatureField.getText().trim();
        String holdTimeText = holdTimeField.getText().trim();
        String operatorId = operatorIdField.getText().trim();

        if (batchId.isEmpty() || temperatureText.isEmpty()
                || holdTimeText.isEmpty() || operatorId.isEmpty()) {

            statusLabel.setText("Please complete all fields.");
            return;
        }

        // Check that the batch exists
        boolean batchExists = false;

        for (String batch : DairyData.batches) {
            String[] fields = batch.split("\\|", -1);

            if (fields.length > 0 && fields[0].equals(batchId)) {
                batchExists = true;
                break;
            }
        }

        if (!batchExists) {
            statusLabel.setText("Batch ID not found. Create the batch first.");
            return;
        }

        double temperature;
        double holdTime;

        try {
            temperature = Double.parseDouble(temperatureText);
            holdTime = Double.parseDouble(holdTimeText);

            if (temperature <= 0 || holdTime <= 0) {
                statusLabel.setText("Temperature and hold time must be positive.");
                return;
            }

        } catch (NumberFormatException e) {
            statusLabel.setText("Enter valid numbers for temperature and hold time.");
            return;
        }

        String date = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        String record = batchId + "|" +
                temperature + "|" +
                holdTime + "|" +
                operatorId + "|" +
                date;

        DairyData.pasteurizationRecords.add(record);

        FileStorage.appendRecord("pasteurization.csv", record);

        tableData.add(record);

        statusLabel.setText("Pasteurization record saved successfully.");

        batchIdField.clear();
        temperatureField.clear();
        holdTimeField.clear();
        operatorIdField.clear();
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
