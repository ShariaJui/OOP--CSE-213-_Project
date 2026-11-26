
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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.beans.property.SimpleStringProperty;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ManagerBreakdownController {

    @FXML
    private TextField machineIdField;

    @FXML
    private TextArea descriptionArea;

    @FXML
    private ComboBox<String> severityComboBox;

    @FXML
    private ComboBox<String> repairStatusComboBox;

    @FXML
    private TableView<String> breakdownTable;

    @FXML
    private TableColumn<String, String> machineIdColumn;

    @FXML
    private TableColumn<String, String> descriptionColumn;

    @FXML
    private TableColumn<String, String> severityColumn;

    @FXML
    private TableColumn<String, String> repairStatusColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        severityComboBox.setItems(
                FXCollections.observableArrayList(
                        "Low", "Medium", "High", "Critical"
                )
        );

        repairStatusComboBox.setItems(
                FXCollections.observableArrayList(
                        "Pending", "Under Repair", "Repaired"
                )
        );

        machineIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        descriptionColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        severityColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        repairStatusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        tableData = FXCollections.observableArrayList(
                DairyData.machineBreakdowns
        );

        breakdownTable.setItems(tableData);
    }

    @FXML
    private void saveBreakdown(ActionEvent event) {

        String machineId = machineIdField.getText().trim();
        String description = descriptionArea.getText().trim();
        String severity = severityComboBox.getValue();
        String repairStatus = repairStatusComboBox.getValue();

        if (machineId.isEmpty()
                || description.isEmpty()
                || severity == null
                || repairStatus == null) {

            showMessage("Please complete all fields.");
            return;
        }

        // Keep the pipe character from breaking the CSV-style record format.
        description = description.replace("|", "/")
                .replace("\n", " ");

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = machineId + "|"
                + description + "|"
                + severity + "|"
                + repairStatus + "|"
                + date;

        DairyData.machineBreakdowns.add(record);

        FileStorage.appendRecord("machine_breakdowns.csv", record);

        tableData.add(record);

        showMessage("Machine breakdown recorded successfully.");

        machineIdField.clear();
        descriptionArea.clear();
        severityComboBox.setValue(null);
        repairStatusComboBox.setValue(null);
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
