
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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ManagerQualityApprovalController {

    @FXML
    private TextField batchIdField;

    @FXML
    private ComboBox<String> approvalComboBox;

    @FXML
    private TextArea noteArea;

    @FXML
    private TableView<String> approvalTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> statusColumn;

    @FXML
    private TableColumn<String, String> noteColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        approvalComboBox.setItems(
                FXCollections.observableArrayList("Approved", "Rejected")
        );

        batchIdColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 0)));

        statusColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 1)));

        noteColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 2)));

        dateColumn.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(getField(data.getValue(), 3)));

        tableData = FXCollections.observableArrayList(
                DairyData.qualityApprovals
        );

        approvalTable.setItems(tableData);
    }

    @FXML
    private void saveApproval(ActionEvent event) {

        String batchId = batchIdField.getText().trim();
        String approval = approvalComboBox.getValue();
        String note = noteArea.getText().trim();

        if (batchId.isEmpty() || approval == null || note.isEmpty()) {
            statusLabel.setText("Please complete all fields.");
            return;
        }

        // Check whether the batch exists
        boolean batchExists = false;

        for (String batch : DairyData.batches) {

            String[] fields = batch.split("\\|", -1);

            if (fields.length > 0 && fields[0].equals(batchId)) {
                batchExists = true;
                break;
            }
        }

        if (!batchExists) {
            statusLabel.setText("Batch ID not found. Please enter a valid batch ID.");
            return;
        }

        // Replace pipe characters to protect the record format
        note = note.replace("|", "/");

        String date = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        String record = batchId + "|" +
                approval + "|" +
                note + "|" +
                date;

        // Save in ArrayList
        DairyData.qualityApprovals.add(record);

        // Save in CSV file
        FileStorage.appendRecord("quality_approval.csv", record);

        // Refresh TableView
        tableData.add(record);

        statusLabel.setText("Quality approval recorded successfully.");

        batchIdField.clear();
        approvalComboBox.setValue(null);
        noteArea.clear();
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
