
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

public class QAChemicalAnalysisController {

    @FXML
    private TextField batchIdField;

    @FXML
    private TextField fatField;

    @FXML
    private TextField proteinField;

    @FXML
    private TextField acidityField;

    @FXML
    private ComboBox<String> resultComboBox;

    @FXML
    private TableView<String> chemicalTable;

    @FXML
    private TableColumn<String, String> batchIdColumn;

    @FXML
    private TableColumn<String, String> fatColumn;

    @FXML
    private TableColumn<String, String> proteinColumn;

    @FXML
    private TableColumn<String, String> acidityColumn;

    @FXML
    private TableColumn<String, String> resultColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        resultComboBox.setItems(
                FXCollections.observableArrayList(
                        "Passed",
                        "Failed",
                        "Needs Further Testing"
                )
        );

        batchIdColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 0)));

        fatColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 1)));

        proteinColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 2)));

        acidityColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 3)));

        resultColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 4)));

        dateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(getField(data.getValue(), 5)));

        tableData = FXCollections.observableArrayList(
                DairyData.chemicalAnalyses
        );

        chemicalTable.setItems(tableData);
    }

    @FXML
    private void saveChemicalAnalysis(ActionEvent event) {

        String batchId = batchIdField.getText().trim();
        String fatText = fatField.getText().trim();
        String proteinText = proteinField.getText().trim();
        String acidityText = acidityField.getText().trim();
        String result = resultComboBox.getValue();

        if (batchId.isEmpty()
                || fatText.isEmpty()
                || proteinText.isEmpty()
                || acidityText.isEmpty()
                || result == null) {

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
            showMessage("Batch ID not found. Enter an existing batch ID.");
            return;
        }

        double fat;
        double protein;
        double acidity;

        try {
            fat = Double.parseDouble(fatText);
            protein = Double.parseDouble(proteinText);
            acidity = Double.parseDouble(acidityText);

            if (!Double.isFinite(fat) || fat < 0 || fat > 100
                    || !Double.isFinite(protein) || protein < 0 || protein > 100
                    || !Double.isFinite(acidity) || acidity < 0 || acidity > 100) {

                showMessage("Enter valid percentages between 0 and 100.");
                return;
            }

        } catch (NumberFormatException e) {
            showMessage("Chemical values must be valid numbers.");
            return;
        }

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String record = batchId + "|"
                + fat + "|"
                + protein + "|"
                + acidity + "|"
                + result + "|"
                + date;

        DairyData.chemicalAnalyses.add(record);

        FileStorage.appendRecord("chemical_analysis.csv", record);

        tableData.add(record);

        showMessage("Chemical analysis saved successfully.");

        batchIdField.clear();
        fatField.clear();
        proteinField.clear();
        acidityField.clear();
        resultComboBox.setValue(null);
    }

    @FXML
    private void backToDashboard(ActionEvent event) {
        Navigation.navigate(
                (Node) event.getSource(),
                "qa-dashboard.fxml"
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
