
package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.scene.text.Text;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ProcessLeaveApplicationController {

    @FXML
    private TextField searchField;

    @FXML
    private TableView<LeaveApplication> leaveTable;

    @FXML
    private TableColumn<LeaveApplication, String> idColumn;

    @FXML
    private TableColumn<LeaveApplication, String> nameColumn;

    @FXML
    private TableColumn<LeaveApplication, String> leaveTypeColumn;

    @FXML
    private TableColumn<LeaveApplication, String> startDateColumn;

    @FXML
    private TableColumn<LeaveApplication, String> endDateColumn;

    @FXML
    private TableColumn<LeaveApplication, String> reasonColumn;

    @FXML
    private TableColumn<LeaveApplication, String> statusColumn;

    @FXML
    private Text messageLabel;

    private ObservableList<LeaveApplication> leaveList =
            FXCollections.observableArrayList();

    // Initialize
    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(
                data -> data.getValue().idProperty()
        );

        nameColumn.setCellValueFactory(
                data -> data.getValue().nameProperty()
        );

        leaveTypeColumn.setCellValueFactory(
                data -> data.getValue().leaveTypeProperty()
        );

        startDateColumn.setCellValueFactory(
                data -> data.getValue().startDateProperty()
        );

        endDateColumn.setCellValueFactory(
                data -> data.getValue().endDateProperty()
        );

        reasonColumn.setCellValueFactory(
                data -> data.getValue().reasonProperty()
        );

        statusColumn.setCellValueFactory(
                data -> data.getValue().statusProperty()
        );

        // Status Dropdown
        leaveTable.setEditable(true);
        statusColumn.setEditable(true);

        statusColumn.setCellFactory(
                ComboBoxTableCell.forTableColumn(
                        "Pending", "Approved", "Rejected"
                )
        );

        statusColumn.setOnEditCommit(event -> {
            event.getRowValue().setStatus(event.getNewValue());
        });

        leaveTable.setItems(leaveList);

        // Sample Leave Applications
        loadSampleApplications();

        messageLabel.setText("Leave applications loaded successfully.");
    }

    // Load Sample Applications
    private void loadSampleApplications() {

        leaveList.add(new LeaveApplication(
                "EMP-101",
                "Rahim Ahmed",
                "Sick Leave",
                "2026-11-28",
                "2026-11-30",
                "Fever and illness",
                "Pending"
        ));

        leaveList.add(new LeaveApplication(
                "EMP-102",
                "Karim Hasan",
                "Casual Leave",
                "2026-11-29",
                "2026-11-29",
                "Personal work",
                "Pending"
        ));

        leaveList.add(new LeaveApplication(
                "EMP-103",
                "Nusrat Jahan",
                "Annual Leave",
                "2026-12-01",
                "2026-12-05",
                "Family vacation",
                "Pending"
        ));

        leaveList.add(new LeaveApplication(
                "EMP-104",
                "Sadia Akter",
                "Sick Leave",
                "2026-12-02",
                "2026-12-03",
                "Medical treatment",
                "Pending"
        ));
    }

    // Search Application
    @FXML
    private void searchApplicationOA(ActionEvent event) {

        String employeeId = searchField.getText().trim();

        if (employeeId.isEmpty()) {
            messageLabel.setText("Please enter an Employee ID.");
            return;
        }

        ObservableList<LeaveApplication> filteredList =
                FXCollections.observableArrayList();

        for (LeaveApplication application : leaveList) {

            if (application.getId().equalsIgnoreCase(employeeId)) {
                filteredList.add(application);
            }
        }

        leaveTable.setItems(filteredList);

        if (filteredList.isEmpty()) {
            messageLabel.setText("No leave application found.");
        } else {
            messageLabel.setText("Leave application found.");
        }
    }

    // Approve Application
    @FXML
    private void approveApplicationOA(ActionEvent event) {

        LeaveApplication selected =
                leaveTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            messageLabel.setText("Please select an application.");
            return;
        }

        selected.setStatus("Approved");
        leaveTable.refresh();

        messageLabel.setText("Leave application approved.");
    }

    // Reject Application
    @FXML
    private void rejectApplicationOA(ActionEvent event) {

        LeaveApplication selected =
                leaveTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            messageLabel.setText("Please select an application.");
            return;
        }

        selected.setStatus("Rejected");
        leaveTable.refresh();

        messageLabel.setText("Leave application rejected.");
    }

    // Save Changes
    @FXML
    private void saveApplicationOA(ActionEvent event) {

        System.out.println("LEAVE APPLICATION RECORDS");
        System.out.println("--------------------------------");

        for (LeaveApplication application : leaveList) {

            System.out.println(
                    application.getId() + " | " +
                            application.getName() + " | " +
                            application.getLeaveType() + " | " +
                            application.getStatus()
            );
        }

        System.out.println("--------------------------------");

        messageLabel.setText("Leave application changes saved successfully.");
    }

    // Leave Application Model
    public static class LeaveApplication {

        private final StringProperty id;
        private final StringProperty name;
        private final StringProperty leaveType;
        private final StringProperty startDate;
        private final StringProperty endDate;
        private final StringProperty reason;
        private final StringProperty status;

        public LeaveApplication(
                String id,
                String name,
                String leaveType,
                String startDate,
                String endDate,
                String reason,
                String status) {

            this.id = new SimpleStringProperty(id);
            this.name = new SimpleStringProperty(name);
            this.leaveType = new SimpleStringProperty(leaveType);
            this.startDate = new SimpleStringProperty(startDate);
            this.endDate = new SimpleStringProperty(endDate);
            this.reason = new SimpleStringProperty(reason);
            this.status = new SimpleStringProperty(status);
        }

        public String getId() {
            return id.get();
        }

        public StringProperty idProperty() {
            return id;
        }

        public String getName() {
            return name.get();
        }

        public StringProperty nameProperty() {
            return name;
        }

        public String getLeaveType() {
            return leaveType.get();
        }

        public StringProperty leaveTypeProperty() {
            return leaveType;
        }

        public String getStartDate() {
            return startDate.get();
        }

        public StringProperty startDateProperty() {
            return startDate;
        }

        public String getEndDate() {
            return endDate.get();
        }

        public StringProperty endDateProperty() {
            return endDate;
        }

        public String getReason() {
            return reason.get();
        }

        public StringProperty reasonProperty() {
            return reason;
        }

        public String getStatus() {
            return status.get();
        }

        public void setStatus(String value) {
            status.set(value);
        }

        public StringProperty statusProperty() {
            return status;
        }
    }
}
