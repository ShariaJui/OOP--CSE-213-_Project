
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class QARejectedBatchLogController {

    @FXML
    private TextField batchIdField;

    @FXML
    private TextArea rejectionReasonArea;

    @FXML
    private TextField rejectedQuantityField;

    @FXML
    private TextField inspectorIdField;

    @FXML
    private TableView<String> rejectedBatchTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> reasonColumn;

    @FXML
    private TableColumn<String, String> quantityColumn;

    @FXML
    private TableColumn<String, String> inspectorColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        batchIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        reasonColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        quantityColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        inspectorColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        tableData = FXCollections.observableArrayList(
                DairyData.rejectedBatchLogs
        );

        rejectedBatchTable.setItems(tableData);
    }

    @FXML
    private void saveRejectedBatch(ActionEvent event) {

        String batchId = batchIdField.getText().trim();
        String reason = rejectionReasonArea.getText().trim();
        String quantityText = rejectedQuantityField.getText().trim();
        String inspectorId = inspectorIdField.getText().trim();

        if (batchId.isEmpty()
                || reason.isEmpty()
                || quantityText.isEmpty()
                || inspectorId.isEmpty()) {

            showMessage("Please complete all fields.");
            return;
        }

        boolean batchExists = false;
        double batchQuantity = 0;

        for (String batch : DairyData.batches) {

            if (getField(batch, 0).equalsIgnoreCase(batchId)) {

                batchExists = true;

                try {
                    batchQuantity = Double.parseDouble(
                            getField(batch, 3)
                    );
                } catch (NumberFormatException e) {
                    showMessage("The batch quantity is invalid.");
                    return;
                }

                break;
            }
        }

        if (!batchExists) {
            showMessage("Batch ID not found. Enter an existing batch ID.");
            return;
        }

        double rejectedQuantity;

        try {
            rejectedQuantity = Double.parseDouble(quantityText);

            if (!Double.isFinite(rejectedQuantity)
                    || rejectedQuantity <= 0) {

                showMessage("Rejected quantity must be a positive number.");
                return;
            }

        } catch (NumberFormatException e) {
            showMessage("Please enter a valid rejected quantity.");
            return;
        }

        if (rejectedQuantity > batchQuantity) {
            showMessage("Rejected quantity cannot exceed batch quantity.");
            return;
        }

        reason = cleanField(reason);
        inspectorId = cleanField(inspectorId);

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = batchId + "|"
                + reason + "|"
                + rejectedQuantity + "|"
                + inspectorId + "|"
                + date;

        DairyData.rejectedBatchLogs.add(record);

        FileStorage.appendRecord("rejected_batches.csv", record);

        tableData.add(record);

        showMessage("Rejected batch record saved successfully.");

        batchIdField.clear();
        rejectionReasonArea.clear();
        rejectedQuantityField.clear();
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
