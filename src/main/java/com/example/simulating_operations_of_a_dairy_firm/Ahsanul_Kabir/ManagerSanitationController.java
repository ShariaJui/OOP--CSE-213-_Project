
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

public class ManagerSanitationController {

    @FXML
    private TextField areaField;

    @FXML
    private ComboBox<String> methodComboBox;

    @FXML
    private TextField employeeIdField;

    @FXML
    private ComboBox<String> resultComboBox;

    @FXML
    private TableView<String> sanitationTable;

    @FXML
    private TableColumn<String, String> areaColumn;

    @FXML
    private TableColumn<String, String> methodColumn;

    @FXML
    private TableColumn<String, String> employeeIdColumn;

    @FXML
    private TableColumn<String, String> resultColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        methodComboBox.setItems(
                FXCollections.observableArrayList(
                        "Hot Water Cleaning",
                        "Chemical Cleaning",
                        "Steam Cleaning",
                        "CIP Cleaning",
                        "Manual Washing"
                )
        );

        resultComboBox.setItems(
                FXCollections.observableArrayList(
                        "Passed",
                        "Failed",
                        "Needs Recleaning"
                )
        );

        areaColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        methodColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        employeeIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        resultColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        tableData = FXCollections.observableArrayList(
                DairyData.sanitationRecords
        );

        sanitationTable.setItems(tableData);
    }

    @FXML
    private void saveSanitation(ActionEvent event) {

        String area = areaField.getText().trim();
        String method = methodComboBox.getValue();
        String employeeId = employeeIdField.getText().trim();
        String result = resultComboBox.getValue();

        if (area.isEmpty()
                || method == null
                || employeeId.isEmpty()
                || result == null) {

            showMessage("Please complete all fields.");
            return;
        }

        // Prevent the pipe character from breaking the record format.
        area = area.replace("|", "/");
        employeeId = employeeId.replace("|", "/");

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = area + "|"
                + method + "|"
                + employeeId + "|"
                + result + "|"
                + date;

        DairyData.sanitationRecords.add(record);

        FileStorage.appendRecord("sanitation.csv", record);

        tableData.add(record);

        showMessage("Sanitation activity recorded successfully.");

        areaField.clear();
        methodComboBox.setValue(null);
        employeeIdField.clear();
        resultComboBox.setValue(null);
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
