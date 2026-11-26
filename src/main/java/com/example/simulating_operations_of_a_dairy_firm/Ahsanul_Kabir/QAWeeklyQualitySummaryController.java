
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

public class QAWeeklyQualitySummaryController {

    @FXML
    private TextField weekField;

    @FXML
    private TextField totalBatchesField;

    @FXML
    private TextField passedBatchesField;

    @FXML
    private TextField failedBatchesField;

    @FXML
    private TextArea remarksArea;

    @FXML
    private Label passRateLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private TableView<String> summaryTable;

    @FXML
    private TableColumn<String, String> weekColumn;

    @FXML
    private TableColumn<String, String> totalColumn;

    @FXML
    private TableColumn<String, String> passedColumn;

    @FXML
    private TableColumn<String, String> failedColumn;

    @FXML
    private TableColumn<String, String> passRateColumn;

    @FXML
    private TableColumn<String, String> remarksColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        weekColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        totalColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        passedColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        failedColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        passRateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        remarksColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 5)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 6)));

        tableData = FXCollections.observableArrayList(
                DairyData.weeklyQualitySummaries
        );

        summaryTable.setItems(tableData);
    }

    @FXML
    private void calculatePassRate(ActionEvent event) {

        try {
            int total = Integer.parseInt(
                    totalBatchesField.getText().trim()
            );

            int passed = Integer.parseInt(
                    passedBatchesField.getText().trim()
            );

            int failed = Integer.parseInt(
                    failedBatchesField.getText().trim()
            );

            if (total <= 0 || passed < 0 || failed < 0) {
                showMessage("Enter a positive total and non-negative results.");
                return;
            }

            if (passed + failed != total) {
                showMessage("Passed + failed must equal total inspected.");
                return;
            }

            double passRate = (passed * 100.0) / total;

            passRateLabel.setText(
                    String.format("%.2f%%", passRate)
            );

            showMessage("Pass rate calculated successfully.");

        } catch (NumberFormatException e) {
            showMessage("Please enter valid whole numbers.");
        }
    }

    @FXML
    private void saveWeeklySummary(ActionEvent event) {

        String week = weekField.getText().trim();
        String remarks = remarksArea.getText().trim();

        if (week.isEmpty()
                || totalBatchesField.getText().trim().isEmpty()
                || passedBatchesField.getText().trim().isEmpty()
                || failedBatchesField.getText().trim().isEmpty()) {

            showMessage("Please complete all required fields.");
            return;
        }

        int total;
        int passed;
        int failed;

        try {
            total = Integer.parseInt(
                    totalBatchesField.getText().trim()
            );

            passed = Integer.parseInt(
                    passedBatchesField.getText().trim()
            );

            failed = Integer.parseInt(
                    failedBatchesField.getText().trim()
            );

        } catch (NumberFormatException e) {
            showMessage("Batch counts must be whole numbers.");
            return;
        }

        if (total <= 0 || passed < 0 || failed < 0) {
            showMessage("Total must be positive; passed and failed cannot be negative.");
            return;
        }

        if (passed + failed != total) {
            showMessage("Passed + failed must equal total inspected.");
            return;
        }

        double passRate = (passed * 100.0) / total;

        String formattedPassRate = String.format("%.2f%%", passRate);

        week = cleanField(week);
        remarks = cleanField(remarks);

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = week + "|"
                + total + "|"
                + passed + "|"
                + failed + "|"
                + formattedPassRate + "|"
                + remarks + "|"
                + date;

        DairyData.weeklyQualitySummaries.add(record);

        FileStorage.appendRecord("weekly_quality_summary.csv", record);

        tableData.add(record);

        passRateLabel.setText(formattedPassRate);

        showMessage("Weekly quality summary saved successfully.");

        weekField.clear();
        totalBatchesField.clear();
        passedBatchesField.clear();
        failedBatchesField.clear();
        remarksArea.clear();
        passRateLabel.setText("Not calculated");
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
