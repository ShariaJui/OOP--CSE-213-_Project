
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

public class QAHygieneTicketController {

    @FXML
    private TextField areaField;

    @FXML
    private TextArea issueDescriptionArea;

    @FXML
    private TextField employeeIdField;

    @FXML
    private ComboBox<String> priorityComboBox;

    @FXML
    private ComboBox<String> statusComboBox;

    @FXML
    private TableView<String> hygieneTable;

    @FXML
    private TableColumn<String, String> areaColumn;

    @FXML
    private TableColumn<String, String> issueColumn;

    @FXML
    private TableColumn<String, String> employeeIdColumn;

    @FXML
    private TableColumn<String, String> priorityColumn;

    @FXML
    private TableColumn<String, String> statusColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        priorityComboBox.setItems(
                FXCollections.observableArrayList(
                        "Low",
                        "Medium",
                        "High",
                        "Critical"
                )
        );

        statusComboBox.setItems(
                FXCollections.observableArrayList(
                        "Open",
                        "In Progress",
                        "Resolved",
                        "Closed"
                )
        );

        areaColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        issueColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        employeeIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        priorityColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        statusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 5)));

        tableData = FXCollections.observableArrayList(
                DairyData.hygieneTickets
        );

        hygieneTable.setItems(tableData);
    }

    @FXML
    private void saveHygieneTicket(ActionEvent event) {

        String area = areaField.getText().trim();
        String issue = issueDescriptionArea.getText().trim();
        String employeeId = employeeIdField.getText().trim();
        String priority = priorityComboBox.getValue();
        String status = statusComboBox.getValue();

        if (area.isEmpty()
                || issue.isEmpty()
                || employeeId.isEmpty()
                || priority == null
                || status == null) {

            showMessage("Please complete all fields.");
            return;
        }

        area = cleanField(area);
        issue = cleanField(issue);
        employeeId = cleanField(employeeId);

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = area + "|"
                + issue + "|"
                + employeeId + "|"
                + priority + "|"
                + status + "|"
                + date;

        DairyData.hygieneTickets.add(record);

        FileStorage.appendRecord("hygiene_tickets.csv", record);

        tableData.add(record);

        showMessage("Hygiene ticket saved successfully.");

        areaField.clear();
        issueDescriptionArea.clear();
        employeeIdField.clear();
        priorityComboBox.setValue(null);
        statusComboBox.setValue(null);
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
