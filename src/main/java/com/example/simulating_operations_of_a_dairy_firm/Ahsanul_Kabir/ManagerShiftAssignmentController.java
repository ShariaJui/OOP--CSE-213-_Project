
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Label;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ManagerShiftAssignmentController {

    @FXML
    private TextField workerIdField;

    @FXML
    private ComboBox<String> shiftComboBox;

    @FXML
    private ComboBox<String> machineLineComboBox;

    @FXML
    private TableView<String> shiftTable;

    @FXML
    private TableColumn<String, String> workerIdColumn;

    @FXML
    private TableColumn<String, String> shiftColumn;

    @FXML
    private TableColumn<String, String> machineLineColumn;

    @FXML
    private TableColumn<String, String> dateColumn;

    @FXML
    private Label statusLabel;

    private ObservableList<String> tableData;

    @FXML
    public void initialize() {

        shiftComboBox.setItems(FXCollections.observableArrayList(
                "Morning", "Evening", "Night"
        ));

        machineLineComboBox.setItems(FXCollections.observableArrayList(
                "Line 1", "Line 2", "Line 3", "Line 4"
        ));

        workerIdColumn.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(
                        getField(data.getValue(), 0)
                )
        );

        shiftColumn.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(
                        getField(data.getValue(), 1)
                )
        );

        machineLineColumn.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(
                        getField(data.getValue(), 2)
                )
        );

        dateColumn.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(
                        getField(data.getValue(), 3)
                )
        );

        tableData = FXCollections.observableArrayList(
                DairyData.shiftAssignments
        );

        shiftTable.setItems(tableData);
    }

    @FXML
    private void saveAssignment(ActionEvent event) {

        String workerId = workerIdField.getText().trim();
        String shift = shiftComboBox.getValue();
        String machineLine = machineLineComboBox.getValue();

        if (workerId.isEmpty() || shift == null || machineLine == null) {
            showMessage("Please enter a worker ID and select a shift and machine line.");
            return;
        }

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd")
        );

        // Check whether this worker already has this shift today.
        for (String record : DairyData.shiftAssignments) {

            String existingWorker = getField(record, 0);
            String existingShift = getField(record, 1);
            String existingLine = getField(record, 2);
            String existingDate = getField(record, 3);

            if (existingDate.equals(date)
                    && existingShift.equals(shift)) {

                if (existingWorker.equalsIgnoreCase(workerId)) {
                    showMessage("This worker already has this shift assigned today.");
                    return;
                }

                if (existingLine.equals(machineLine)) {
                    showMessage("This machine line already has a worker assigned to this shift today.");
                    return;
                }
            }
        }

        String record = workerId + "|" + shift + "|" + machineLine + "|" + date;

        DairyData.shiftAssignments.add(record);

        FileStorage.appendRecord("shift_assignments.csv", record);

        tableData.add(record);

        showMessage("Shift assignment saved successfully.");

        workerIdField.clear();
        shiftComboBox.setValue(null);
        machineLineComboBox.setValue(null);
    }

    @FXML
    private void backToDashboard(ActionEvent event) {
        Navigation.navigate(
                (javafx.scene.Node) event.getSource(),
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
